package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLegacySpendLimitWindowAdjuster(double step) implements LegacySpendLimitWindowFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LegacySpendLimitWindow item, double value) {
        return Numbers.roundTo(value, step);
    }
}
