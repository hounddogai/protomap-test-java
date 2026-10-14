package com.acme.finance.revrec.billing.billingsegment;

public record StrictBillingSlotAttemptsOffsetAdjuster(double weight) implements StrictBillingSlotModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(StrictBillingSlot item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
