package com.acme.finance.taxops.taxreturn.plan;

public record PercentPendingTaxReturnRecordAdjuster(double percent) implements PendingTaxReturnRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingTaxReturnRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
