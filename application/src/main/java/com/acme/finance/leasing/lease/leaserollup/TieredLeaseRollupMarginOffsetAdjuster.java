package com.acme.finance.leasing.lease.leaserollup;

public record TieredLeaseRollupMarginOffsetAdjuster(double weight) implements TieredLeaseRollupAdjuster {
    @Override
    public String describe() {
        return String.format("plus margin times %s", weight);
    }

    @Override
    public double adjust(TieredLeaseRollup item, double value) {
        return value + item.getMargin() * weight;
    }
}
