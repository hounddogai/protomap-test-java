package com.acme.finance.credit.limitbreach.metric;

public record PercentLimitBreachMetricAdjuster(double percent) implements LimitBreachMetricModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LimitBreachMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
