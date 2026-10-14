package com.acme.finance.regreport.statutoryreturn.returndraft;

public record PercentRollingStatutoryReturnSummaryAdjuster(
        double percent) implements RollingStatutoryReturnSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RollingStatutoryReturnSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
