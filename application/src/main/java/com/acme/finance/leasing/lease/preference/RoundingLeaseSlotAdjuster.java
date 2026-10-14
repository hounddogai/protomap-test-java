package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseSlotAdjuster(double step) implements LeaseSlotModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
