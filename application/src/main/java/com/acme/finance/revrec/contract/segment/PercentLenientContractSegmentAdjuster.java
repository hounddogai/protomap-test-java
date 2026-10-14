package com.acme.finance.revrec.contract.segment;

public record PercentLenientContractSegmentAdjuster(double percent) implements LenientContractSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(LenientContractSegment item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
