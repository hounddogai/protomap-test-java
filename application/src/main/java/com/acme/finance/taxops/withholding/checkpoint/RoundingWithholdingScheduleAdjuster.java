package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingWithholdingScheduleAdjuster(double step) implements WithholdingScheduleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(WithholdingSchedule item, double value) {
        return Numbers.roundTo(value, step);
    }
}
