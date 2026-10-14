package com.acme.finance.spendctl.policybreach.adjustment;

public record ManualPolicyBreachAdjustmentFxRateOffsetAdjuster(
        double weight) implements ManualPolicyBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("plus fx rate times %s", weight);
    }

    @Override
    public double adjust(ManualPolicyBreachAdjustment item, double value) {
        return value + item.getFxRate() * weight;
    }
}
