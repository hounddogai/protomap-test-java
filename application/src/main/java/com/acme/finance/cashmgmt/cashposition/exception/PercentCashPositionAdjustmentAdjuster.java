package com.acme.finance.cashmgmt.cashposition.exception;

public record PercentCashPositionAdjustmentAdjuster(double percent) implements CashPositionAdjustmentFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(CashPositionAdjustment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
