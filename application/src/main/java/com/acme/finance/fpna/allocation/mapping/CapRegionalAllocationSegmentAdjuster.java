package com.acme.finance.fpna.allocation.mapping;

public record CapRegionalAllocationSegmentAdjuster(double cap) implements RegionalAllocationSegmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(RegionalAllocationSegment item, double value) {
        return Math.min(value, cap);
    }
}
