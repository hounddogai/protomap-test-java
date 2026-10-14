package com.acme.finance.closeops.accrual.adjustment;

public record PercentAccrualSummaryAdjuster(double percent) implements AccrualSummaryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AccrualSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
