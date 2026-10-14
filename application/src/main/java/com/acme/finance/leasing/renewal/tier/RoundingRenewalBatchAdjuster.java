package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRenewalBatchAdjuster(double step) implements RenewalBatchFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RenewalBatch item, double value) {
        return Numbers.roundTo(value, step);
    }
}
