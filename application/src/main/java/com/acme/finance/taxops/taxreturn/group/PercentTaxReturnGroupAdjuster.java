package com.acme.finance.taxops.taxreturn.group;

public record PercentTaxReturnGroupAdjuster(double percent) implements TaxReturnGroupStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnGroup item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
