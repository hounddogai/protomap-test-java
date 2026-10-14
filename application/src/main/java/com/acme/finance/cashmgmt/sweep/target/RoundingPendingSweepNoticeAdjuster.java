package com.acme.finance.cashmgmt.sweep.target;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingSweepNoticeAdjuster(double step) implements PendingSweepNoticeModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingSweepNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
