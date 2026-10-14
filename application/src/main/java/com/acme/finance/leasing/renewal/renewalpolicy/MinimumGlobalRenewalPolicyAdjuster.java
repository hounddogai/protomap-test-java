package com.acme.finance.leasing.renewal.renewalpolicy;

public record MinimumGlobalRenewalPolicyAdjuster(double minimum) implements GlobalRenewalPolicyStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalRenewalPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
