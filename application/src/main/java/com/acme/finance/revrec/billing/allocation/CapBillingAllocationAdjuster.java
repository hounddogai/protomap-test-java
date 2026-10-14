package com.acme.finance.revrec.billing.allocation;

public record CapBillingAllocationAdjuster(double cap) implements BillingAllocationStep {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BillingAllocation item, double value) {
        return Math.min(value, cap);
    }
}
