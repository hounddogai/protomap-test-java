package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseEstimateAdjuster(double step) implements LeaseEstimateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseEstimate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
