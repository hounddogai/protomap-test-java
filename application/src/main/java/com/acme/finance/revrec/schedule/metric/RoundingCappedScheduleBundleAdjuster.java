package com.acme.finance.revrec.schedule.metric;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedScheduleBundleAdjuster(double step) implements CappedScheduleBundleFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedScheduleBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
