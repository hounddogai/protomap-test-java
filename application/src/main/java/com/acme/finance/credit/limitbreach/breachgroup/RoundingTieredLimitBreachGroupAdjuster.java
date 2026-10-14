package com.acme.finance.credit.limitbreach.breachgroup;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredLimitBreachGroupAdjuster(double step) implements TieredLimitBreachGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredLimitBreachGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
