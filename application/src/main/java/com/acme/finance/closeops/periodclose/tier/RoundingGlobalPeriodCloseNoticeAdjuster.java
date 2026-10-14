package com.acme.finance.closeops.periodclose.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingGlobalPeriodCloseNoticeAdjuster(double step) implements GlobalPeriodCloseNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(GlobalPeriodCloseNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
