package com.acme.finance.fpna.headcountplan.checkpoint;

public record RollingHeadcountPlanOverrideFloorValueOffsetAdjuster(
        double weight) implements RollingHeadcountPlanOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(RollingHeadcountPlanOverride item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
