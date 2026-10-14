package com.acme.finance.spendctl.spendlimit.window;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSpendLimitGroupAdjuster(double step) implements SpendLimitGroupModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SpendLimitGroup item, double value) {
        return Numbers.roundTo(value, step);
    }
}
