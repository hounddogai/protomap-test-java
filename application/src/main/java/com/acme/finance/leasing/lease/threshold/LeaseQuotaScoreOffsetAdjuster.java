package com.acme.finance.leasing.lease.threshold;

public record LeaseQuotaScoreOffsetAdjuster(double weight) implements LeaseQuotaStep {
    @Override
    public String describe() {
        return String.format("plus score times %s", weight);
    }

    @Override
    public double adjust(LeaseQuota item, double value) {
        return value + item.getScore() * weight;
    }
}
