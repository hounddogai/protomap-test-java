package com.acme.finance.leasing.renewal.renewalpolicy;

public record MinimumFallbackRenewalPolicyAdjuster(double minimum) implements FallbackRenewalPolicyStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(FallbackRenewalPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
