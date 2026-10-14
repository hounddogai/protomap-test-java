package com.acme.finance.leasing.renewal.renewalpolicy;

public record PercentGlobalRenewalPolicyAdjuster(double percent) implements GlobalRenewalPolicyStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalRenewalPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
