package com.acme.finance.revrec.billing.template;

public record PercentBillingMetricAdjuster(double percent) implements BillingMetricAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingMetric item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
