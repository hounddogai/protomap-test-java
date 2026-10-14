package com.acme.finance.credit.limitbreach.metric;

public record PercentLimitBreachEntryAdjuster(double percent) implements LimitBreachEntryAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachEntry item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
