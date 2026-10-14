package com.acme.finance.leasing.lease.slot;

public record ManualLeaseRollupCostOffsetAdjuster(double weight) implements ManualLeaseRollupFactor {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(ManualLeaseRollup item, double value) {
        return value + item.getCost() * weight;
    }
}
