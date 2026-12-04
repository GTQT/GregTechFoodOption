package gregtechfoodoption.loader.recipe.chain;

import forestry.api.arboriculture.EnumForestryWoodType;
import forestry.api.arboriculture.EnumGermlingType;
import forestry.api.arboriculture.ITree;
import forestry.api.arboriculture.TreeManager;
import forestry.api.arboriculture.WoodBlockKind;
import forestry.arboriculture.ModuleArboriculture;
import forestry.arboriculture.genetics.TreeDefinition;
import net.minecraft.item.ItemStack;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ForestryTreeHandler {
    public static List<ItemStack> treeist = new ArrayList<>();
    public static Map<ItemStack, List<ItemStack>> products = new HashMap<>();

    public static void generateForestryTrees() {
        for (TreeDefinition tree : TreeDefinition.values()) {
            String speciesUID = tree.getUID();
            int logMeta = tree.getMetadata();

            ItemStack sapling = tree.getMemberStack(EnumGermlingType.SAPLING);

            ItemStack log = ItemStack.EMPTY;
            EnumForestryWoodType woodType = EnumForestryWoodType.byMetadata(logMeta);
            if (woodType != null) {
                log = TreeManager.woodAccess.getStack(woodType, WoodBlockKind.LOG, false);
            }

            var leaves = ModuleArboriculture.getBlocks().getDecorativeLeaves(speciesUID);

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