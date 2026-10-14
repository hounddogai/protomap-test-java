package com.acme.finance.revrec.billing.allocation;

public record BillingMappingLimitOffsetAdjuster(double weight) implements BillingMappingStep {
    @Override
    public String describe() {
        return String.format("plus limit times %s", weight);
    }

    @Override
    public double adjust(BillingMapping item, double value) {
        return value + (double) item.getLimit() * weight;
    }
}
