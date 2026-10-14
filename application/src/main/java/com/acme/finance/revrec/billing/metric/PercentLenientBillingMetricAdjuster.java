package com.acme.finance.revrec.billing.metric;

public record PercentLenientBillingMetricAdjuster(double percent) implements LenientBillingMetricModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientBillingMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
