package com.acme.finance.fpna.allocation.overrideitem;

public record CapAllocationRecordAdjuster(double cap) implements AllocationRecordFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AllocationRecord item, double value) {
        return Math.min(value, cap);
    }
}
