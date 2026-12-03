package com.bladecoldsteel.invigorateddimensions.util.ritual;

import net.minecraft.block.Block;
import net.minecraft.fluid.Fluid;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.registries.ForgeRegistries;

public class RitualDefinition {
    public final RitualType type;
    public final ResourceLocation dimension;
    public final ResourceLocation input;
    public final ResourceLocation output;
    public final RitualSpecifics ritualSpecifics;

    public RitualDefinition(RitualType type, ResourceLocation dimension, ResourceLocation input, ResourceLocation output, RitualSpecifics specifics) {
        this.type = type;
        this.dimension = dimension;
        this.output = output;
        this.input = input;
        this.ritualSpecifics = specifics;
    }

    public RitualType getType() {
        return type;
    }

    public ResourceLocation getDimension() {
        return dimension;
    }

    public ResourceLocation getOutput() {
        return output;
    }

    public ResourceLocation getInput() {
        return input;
    }

    public RitualSpecifics getRitualSpecifics() {
        return ritualSpecifics;
    }

    public static class FireType implements RitualSpecifics {
        public final ResourceLocation fireType;

        public FireType(ResourceLocation fireType) {
            this.fireType = fireType;
        }

        public Block toBlock() {
            return ForgeRegistries.BLOCKS.getValue(fireType);
        }
    }

    public static class FluidType implements RitualSpecifics {
        public final ResourceLocation fluidType;

        public FluidType(ResourceLocation fluidType) {
            this.fluidType = fluidType;
        }

        public Fluid toFluid() {
            return ForgeRegistries.FLUIDS.getValue(fluidType);
        }
    }

    public static class HeightType implements RitualSpecifics {
        public final int height;
        public final String aboveBelow;

        public HeightType(int height, String aboveBelow) {
            this.height = height;
            this.aboveBelow = aboveBelow;
        }

        public boolean aboveHeight() {
            return aboveBelow.equals("above");
        }

        public boolean belowHeight() {
            return aboveBelow.equals("below");
        }
    }

    public interface RitualSpecifics {
    }
}
