package com.acme.finance.revrec.billing.allocation;

public record MinimumBillingAllocationAdjuster(double minimum) implements BillingAllocationStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingAllocation item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
