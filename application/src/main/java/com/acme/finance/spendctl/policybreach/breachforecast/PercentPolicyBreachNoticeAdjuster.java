package com.acme.finance.spendctl.policybreach.breachforecast;

public record PercentPolicyBreachNoticeAdjuster(double percent) implements PolicyBreachNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
