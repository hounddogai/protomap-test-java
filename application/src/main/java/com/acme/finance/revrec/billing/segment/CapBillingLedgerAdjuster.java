package com.acme.finance.revrec.billing.segment;

public record CapBillingLedgerAdjuster(double cap) implements BillingLedgerStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingLedger item, double value) {
        return Math.min(value, cap);
    }
}
