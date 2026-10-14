package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseQuotaAdjuster(double step) implements LeaseQuotaStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
