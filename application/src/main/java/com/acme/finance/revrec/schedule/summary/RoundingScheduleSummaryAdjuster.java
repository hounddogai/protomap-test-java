package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingScheduleSummaryAdjuster(double step) implements ScheduleSummaryModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ScheduleSummary item, double value) {
        return Numbers.roundTo(value, step);
    }
}
