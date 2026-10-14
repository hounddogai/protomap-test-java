package com.acme.finance.leasing.amortization.template;

public record AmortizationProfileRetriesOffsetAdjuster(double weight) implements AmortizationProfileAdjuster {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(AmortizationProfile item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
