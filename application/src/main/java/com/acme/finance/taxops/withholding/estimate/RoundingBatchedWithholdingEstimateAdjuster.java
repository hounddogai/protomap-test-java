package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedWithholdingEstimateAdjuster(double step) implements BatchedWithholdingEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedWithholdingEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
