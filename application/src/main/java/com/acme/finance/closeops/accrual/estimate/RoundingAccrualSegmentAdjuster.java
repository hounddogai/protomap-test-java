package com.acme.finance.closeops.accrual.estimate;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualSegmentAdjuster(double step) implements AccrualSegmentModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
