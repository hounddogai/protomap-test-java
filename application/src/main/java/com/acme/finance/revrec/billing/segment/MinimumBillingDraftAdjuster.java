package com.acme.finance.revrec.billing.segment;

public record MinimumBillingDraftAdjuster(double minimum) implements BillingDraftFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
