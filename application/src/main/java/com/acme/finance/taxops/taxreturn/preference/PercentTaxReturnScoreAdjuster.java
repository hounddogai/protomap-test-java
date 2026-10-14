package com.acme.finance.taxops.taxreturn.preference;

public record PercentTaxReturnScoreAdjuster(double percent) implements TaxReturnScoreStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
