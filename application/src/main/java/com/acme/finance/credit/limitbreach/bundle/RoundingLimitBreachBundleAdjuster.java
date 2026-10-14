package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachBundleAdjuster(double step) implements LimitBreachBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
