package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduledWithholdingNoticeAdjuster(double step) implements ScheduledWithholdingNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduledWithholdingNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
