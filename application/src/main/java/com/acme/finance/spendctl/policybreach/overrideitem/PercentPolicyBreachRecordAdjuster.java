package com.acme.finance.spendctl.policybreach.overrideitem;

public record PercentPolicyBreachRecordAdjuster(double percent) implements PolicyBreachRecordStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PolicyBreachRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
