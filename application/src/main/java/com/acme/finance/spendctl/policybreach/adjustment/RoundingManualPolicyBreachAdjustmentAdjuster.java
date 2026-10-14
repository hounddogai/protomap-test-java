package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualPolicyBreachAdjustmentAdjuster(double step) implements ManualPolicyBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualPolicyBreachAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
