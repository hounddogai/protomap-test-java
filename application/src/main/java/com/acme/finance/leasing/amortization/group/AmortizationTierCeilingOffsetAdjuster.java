package com.acme.finance.leasing.amortization.group;

public record AmortizationTierCeilingOffsetAdjuster(double weight) implements AmortizationTierFactor {
    @Override
    public String describe() {
        return String.format("plus ceiling times %s", weight);
    }

    @Override
    public double adjust(AmortizationTier item, double value) {
        return value + item.getCeiling() * weight;
    }
}
