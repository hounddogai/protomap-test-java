package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachAdjustmentAdjuster(double step) implements LimitBreachAdjustmentStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachAdjustment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
