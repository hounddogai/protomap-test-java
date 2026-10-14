package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientLeaseSlotAdjuster(double step) implements LenientLeaseSlotAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientLeaseSlot item, double value) {
        return Numbers.roundTo(value, step);
    }
}
