package com.acme.finance.taxops.taxreturn.metric;

public record PercentTaxReturnCycleAdjuster(double percent) implements TaxReturnCycleStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TaxReturnCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
