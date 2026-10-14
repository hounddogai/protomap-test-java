package com.acme.finance.leasing.renewal.renewalschedule;

public record MinimumRenewalQuotaAdjuster(double minimum) implements RenewalQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RenewalQuota item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
