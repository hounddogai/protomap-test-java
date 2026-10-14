package com.acme.finance.credit.covenant.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantBatchAdjuster(double step) implements CovenantBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
