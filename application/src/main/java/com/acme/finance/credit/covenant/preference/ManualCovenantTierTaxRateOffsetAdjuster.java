package com.acme.finance.credit.covenant.preference;

public record ManualCovenantTierTaxRateOffsetAdjuster(double weight) implements ManualCovenantTierAdjuster {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(ManualCovenantTier item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
