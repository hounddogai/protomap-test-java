package com.acme.finance.revrec.billing.group;

public record MinimumBillingGroupAdjuster(double minimum) implements BillingGroupFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BillingGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
