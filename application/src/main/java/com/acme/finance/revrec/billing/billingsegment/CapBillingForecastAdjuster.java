package com.acme.finance.revrec.billing.billingsegment;

public record CapBillingForecastAdjuster(double cap) implements BillingForecastFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingForecast item, double value) {
        return Math.min(value, cap);
    }
}
