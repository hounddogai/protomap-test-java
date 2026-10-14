package com.acme.finance.leasing.renewal.renewalpolicy;

public record PercentFallbackRenewalPolicyAdjuster(double percent) implements FallbackRenewalPolicyStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(FallbackRenewalPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
