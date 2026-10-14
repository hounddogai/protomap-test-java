package com.acme.finance.revrec.billing.billingsegment;

public record CapStrictBillingSlotAdjuster(double cap) implements StrictBillingSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(StrictBillingSlot item, double value) {
        return Math.min(value, cap);
    }
}
