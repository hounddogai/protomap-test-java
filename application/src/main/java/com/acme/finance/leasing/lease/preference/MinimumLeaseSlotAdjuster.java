package com.acme.finance.leasing.lease.preference;

public record MinimumLeaseSlotAdjuster(double minimum) implements LeaseSlotModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(LeaseSlot item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
