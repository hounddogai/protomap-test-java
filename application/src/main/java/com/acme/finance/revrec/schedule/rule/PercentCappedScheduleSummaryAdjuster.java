package com.acme.finance.revrec.schedule.rule;

public record PercentCappedScheduleSummaryAdjuster(double percent) implements CappedScheduleSummaryStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CappedScheduleSummary item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
