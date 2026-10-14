package com.acme.finance.taxops.filing.variance;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedFilingBaselineAdjuster(double step) implements BatchedFilingBaselineFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedFilingBaseline item, double value) {
        return Numbers.roundTo(value, step);
    }
}
