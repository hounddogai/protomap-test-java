package com.acme.finance.closeops.periodclose.rule;

public record PercentPeriodCloseAssignmentAdjuster(double percent) implements PeriodCloseAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PeriodCloseAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
