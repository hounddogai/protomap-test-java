package com.acme.finance.cashmgmt.cashposition.template;

public record PercentCashPositionAssignmentAdjuster(double percent) implements CashPositionAssignmentStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
