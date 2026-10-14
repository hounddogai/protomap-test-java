package com.acme.finance.credit.limitbreach.recorditem;

public record PercentLimitBreachRecordAdjuster(double percent) implements LimitBreachRecordFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
