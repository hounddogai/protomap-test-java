package com.acme.finance.closeops.periodclose.rule;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPeriodCloseNoticeAdjuster(double step) implements PeriodCloseNoticeModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PeriodCloseNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
