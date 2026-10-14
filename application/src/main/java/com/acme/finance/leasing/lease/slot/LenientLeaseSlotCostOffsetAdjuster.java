package com.acme.finance.leasing.lease.slot;

public record LenientLeaseSlotCostOffsetAdjuster(double weight) implements LenientLeaseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("plus cost times %s", weight);
    }

    @Override
    public double adjust(LenientLeaseSlot item, double value) {
        return value + item.getCost() * weight;
    }
}
