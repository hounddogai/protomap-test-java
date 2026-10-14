package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedCreditLineOverrideAdjuster(double step) implements CappedCreditLineOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedCreditLineOverride item, double value) {
        return Numbers.roundTo(value, step);
    }
}
