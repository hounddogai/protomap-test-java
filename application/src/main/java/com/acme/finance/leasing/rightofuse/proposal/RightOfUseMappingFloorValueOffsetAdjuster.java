package com.acme.finance.leasing.rightofuse.proposal;

public record RightOfUseMappingFloorValueOffsetAdjuster(double weight) implements RightOfUseMappingFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(RightOfUseMapping item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
