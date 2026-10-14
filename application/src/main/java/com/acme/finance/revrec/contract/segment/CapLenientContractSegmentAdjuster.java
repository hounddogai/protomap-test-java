package com.acme.finance.revrec.contract.segment;

public record CapLenientContractSegmentAdjuster(double cap) implements LenientContractSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(LenientContractSegment item, double value) {
        return Math.min(value, cap);
    }
}
