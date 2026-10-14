package com.acme.finance.revrec.billing.segment;

public record CapBillingDraftAdjuster(double cap) implements BillingDraftFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingDraft item, double value) {
        return Math.min(value, cap);
    }
}
