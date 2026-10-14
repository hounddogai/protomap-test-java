package com.acme.finance.leasing.lease.preference;

public record CapLeaseSlotAdjuster(double cap) implements LeaseSlotModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LeaseSlot item, double value) {
        return Math.min(value, cap);
    }
}
