package com.acme.finance.investor.capitalcall.template;

public record WeightedCapitalCallTierFloorValueOffsetAdjuster(
        double weight) implements WeightedCapitalCallTierModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(WeightedCapitalCallTier item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
