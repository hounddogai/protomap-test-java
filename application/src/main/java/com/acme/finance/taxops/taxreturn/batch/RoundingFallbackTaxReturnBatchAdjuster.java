package com.acme.finance.taxops.taxreturn.batch;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackTaxReturnBatchAdjuster(double step) implements FallbackTaxReturnBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackTaxReturnBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
