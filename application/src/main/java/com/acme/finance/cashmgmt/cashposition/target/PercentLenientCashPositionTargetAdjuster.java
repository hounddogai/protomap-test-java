package com.acme.finance.cashmgmt.cashposition.target;

public record PercentLenientCashPositionTargetAdjuster(double percent) implements LenientCashPositionTargetAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientCashPositionTarget item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
