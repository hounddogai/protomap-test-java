package com.acme.finance.leasing.rightofuse.exception;

public record PercentRightOfUseSummaryAdjuster(double percent) implements RightOfUseSummaryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RightOfUseSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
