package com.acme.finance.leasing.lease.slot;

public record PercentLenientLeaseSlotAdjuster(double percent) implements LenientLeaseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientLeaseSlot item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
