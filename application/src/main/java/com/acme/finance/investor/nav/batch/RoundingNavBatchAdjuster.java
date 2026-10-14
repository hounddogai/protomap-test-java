package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavBatchAdjuster(double step) implements NavBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
