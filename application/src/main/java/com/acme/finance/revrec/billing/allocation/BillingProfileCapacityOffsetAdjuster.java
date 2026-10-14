package com.acme.finance.revrec.billing.allocation;

public record BillingProfileCapacityOffsetAdjuster(double weight) implements BillingProfileModifier {
    @Override
    public String describe() {
        return String.format("plus capacity times %s", weight);
    }

    @Override
    public double adjust(BillingProfile item, double value) {
        return value + (double) item.getCapacity() * weight;
    }
}
