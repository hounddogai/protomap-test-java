package com.acme.finance.spendctl.policybreach.regionalbreachwindow;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptivePolicyBreachWindowAdjuster(double step) implements AdaptivePolicyBreachWindowStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptivePolicyBreachWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
