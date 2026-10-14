package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualLeaseQuotaAdjuster(double step) implements ManualLeaseQuotaFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualLeaseQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
