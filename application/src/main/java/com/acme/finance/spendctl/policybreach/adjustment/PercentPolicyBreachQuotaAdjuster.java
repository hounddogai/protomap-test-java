package com.acme.finance.spendctl.policybreach.adjustment;

public record PercentPolicyBreachQuotaAdjuster(double percent) implements PolicyBreachQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachQuota item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
