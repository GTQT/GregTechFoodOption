package gregtechfoodoption.loader.recipe.chain;

import binnie.extratrees.genetics.ETTreeDefinition;
import binnie.extratrees.modules.ModuleWood;
import binnie.extratrees.wood.EnumETLog;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.ITree;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.WoodBlockKind;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BinnieTreeHandler {
    public static List<ItemStack> treeist = new ArrayList<>();
    public static Map<ItemStack, List<ItemStack>> products = new HashMap<>();

    public static void generateBinnieTrees() {
        for (ETTreeDefinition tree : ETTreeDefinition.values()) {
            String speciesUID = tree.getUID();
            int logMeta = tree.getMetadata();

            ItemStack sapling = tree.getMemberStack(EnumGermlingType.SAPLING);

            ItemStack log = ItemStack.EMPTY;
            EnumETLog woodType = EnumETLog.byMetadata(logMeta);
            if (woodType != null) {
                log = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.LOG, false);
            }

            var leaves = ModuleWood.speciesToLeavesDecorative.get(speciesUID);

            treeist.add(sapling);
            treeist.add(log);

            List<ItemStack> productList = new ArrayList<>();
            productList.add(log);
            productList.add(leaves);

            ITree individual = tree.getIndividual();
            if (individual.canBearFruit()) {
                individual.getProducts().keySet().forEach(product -> {
                    if (!product.isEmpty()) {
                        productList.add(product.copy());
                    }
                });
                individual.getSpecialties().keySet().forEach(specialty -> {
                    if (!specialty.isEmpty()) {
                        productList.add(specialty.copy());
                    }
                });
            }

            products.put(sapling, productList);
        }
    }
}