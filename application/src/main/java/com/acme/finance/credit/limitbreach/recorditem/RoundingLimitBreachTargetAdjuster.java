package com.acme.finance.credit.limitbreach.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachTargetAdjuster(double step) implements LimitBreachTargetFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachTarget item, double value) {
        return Numbers.roundTo(value, step);
    }
}
