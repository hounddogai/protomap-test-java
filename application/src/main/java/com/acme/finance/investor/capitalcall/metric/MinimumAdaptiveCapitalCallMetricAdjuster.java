package com.acme.finance.investor.capitalcall.metric;

public record MinimumAdaptiveCapitalCallMetricAdjuster(double minimum) implements AdaptiveCapitalCallMetricModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveCapitalCallMetric item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
