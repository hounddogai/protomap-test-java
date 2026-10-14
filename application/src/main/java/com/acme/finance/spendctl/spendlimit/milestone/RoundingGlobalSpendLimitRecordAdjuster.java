package com.acme.finance.spendctl.spendlimit.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalSpendLimitRecordAdjuster(double step) implements GlobalSpendLimitRecordStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalSpendLimitRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
