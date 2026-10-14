package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPoolNoticeAdjuster(double step) implements TieredPoolNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPoolNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
