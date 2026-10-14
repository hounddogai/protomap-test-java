package com.acme.finance.leasing.amortization.policy;

public record RegionalAmortizationProfileCostOffsetAdjuster(
        double weight) implements RegionalAmortizationProfileModifier {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(RegionalAmortizationProfile item, double value) {
        return value + item.getCost() * weight;
    }
}
