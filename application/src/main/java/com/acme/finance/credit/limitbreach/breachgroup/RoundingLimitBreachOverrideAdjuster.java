package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachOverrideAdjuster(double step) implements LimitBreachOverrideFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
