package com.acme.finance.spendctl.policybreach.rollup;

public record PercentManualPolicyBreachRecordAdjuster(double percent) implements ManualPolicyBreachRecordModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ManualPolicyBreachRecord item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
