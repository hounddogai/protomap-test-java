package com.acme.finance.revrec.contract.segment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientContractSegmentAdjuster(double step) implements LenientContractSegmentAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientContractSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
