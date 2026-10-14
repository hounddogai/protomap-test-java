package com.acme.finance.leasing.renewal.renewalschedule;

public record MinimumBatchedRenewalGroupAdjuster(double minimum) implements BatchedRenewalGroupStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedRenewalGroup item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
