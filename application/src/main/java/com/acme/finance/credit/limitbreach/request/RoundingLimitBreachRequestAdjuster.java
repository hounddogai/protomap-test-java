package com.acme.finance.credit.limitbreach.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachRequestAdjuster(double step) implements LimitBreachRequestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachRequest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
