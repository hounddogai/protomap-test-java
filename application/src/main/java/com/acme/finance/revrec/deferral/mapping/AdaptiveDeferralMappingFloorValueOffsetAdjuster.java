package com.acme.finance.revrec.deferral.mapping;

public record AdaptiveDeferralMappingFloorValueOffsetAdjuster(double weight) implements AdaptiveDeferralMappingFactor {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(AdaptiveDeferralMapping item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
