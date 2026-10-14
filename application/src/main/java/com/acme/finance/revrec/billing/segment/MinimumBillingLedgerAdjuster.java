package com.acme.finance.revrec.billing.segment;

public record MinimumBillingLedgerAdjuster(double minimum) implements BillingLedgerStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
