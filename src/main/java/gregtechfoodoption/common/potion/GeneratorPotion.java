package gregtechfoodoption.common.potion;

import gregtech.api.capability.GregtechCapabilities;
import gregtech.api.capability.IEnergyContainer;
import gregtech.api.metatileentity.MetaTileEntity;
import gregtech.api.util.GTUtility;
import gregtechfoodoption.GTFOConfig;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.World;

import static gregtech.api.GTValues.V;

public class GeneratorPotion extends GTFOPotion {
    public static final String TAG_NAME = "gregtechfoodoption - generator";
    public static GeneratorPotion INSTANCE = null;

    public GeneratorPotion() {
        super("generator", false, 0x51f5d1, 0);
        INSTANCE = this;
    }

    @Override
    public boolean isReady(int duration, int amplifier) {
        return true;
    }

    @Override
    public void performEffect(EntityLivingBase entity, int amplifier) {
        if (!(entity instanceof EntityPlayer)) {
            return;
        }
        EntityPlayer player = (EntityPlayer) entity;
        World world = player.world;
        if (world.isRemote) {
            return;
        }

        BlockPos playerPos = player.getPosition();
        int range = 5;
        int energyToAdd = Math.toIntExact(V[amplifier]);

        for (int x = -range; x <= range; x++) {
            for (int y = -range; y <= range; y++) {
                for (int z = -range; z <= range; z++) {
                    MetaTileEntity mte = GTUtility.getMetaTileEntity(world, playerPos.add(x, y, z));
                    if (mte == null) {
                        continue;
                    }
                    IEnergyContainer container = mte.getCapability(GregtechCapabilities.CAPABILITY_ENERGY_CONTAINER, null);
                    if (container != null && container.getEnergyCanBeInserted() > 0) {
                        container.addEnergy(energyToAdd);
                    }
                }
            }
        }
    }

    @Override
    protected boolean canRender() {
        return GTFOConfig.gtfoPotionConfig.creativity;
    }
}
