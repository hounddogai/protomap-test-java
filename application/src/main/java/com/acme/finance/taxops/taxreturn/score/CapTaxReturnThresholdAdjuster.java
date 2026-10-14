package com.acme.finance.taxops.taxreturn.score;

public record CapTaxReturnThresholdAdjuster(double cap) implements TaxReturnThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxReturnThreshold item, double value) {
        return Math.min(value, cap);
    }
}
