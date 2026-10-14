package com.acme.finance.revrec.billing.billingdigest;

public record MinimumManualBillingPolicyAdjuster(double minimum) implements ManualBillingPolicyFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ManualBillingPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
