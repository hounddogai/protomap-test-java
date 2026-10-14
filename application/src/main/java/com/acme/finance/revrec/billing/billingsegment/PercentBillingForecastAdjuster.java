package com.acme.finance.revrec.billing.billingsegment;

public record PercentBillingForecastAdjuster(double percent) implements BillingForecastFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(BillingForecast item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
