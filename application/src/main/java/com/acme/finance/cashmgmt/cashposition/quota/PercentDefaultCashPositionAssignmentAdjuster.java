package com.acme.finance.cashmgmt.cashposition.quota;

public record PercentDefaultCashPositionAssignmentAdjuster(
        double percent) implements DefaultCashPositionAssignmentModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(DefaultCashPositionAssignment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
