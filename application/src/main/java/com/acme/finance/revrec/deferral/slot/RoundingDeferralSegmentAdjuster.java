package com.acme.finance.revrec.deferral.slot;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralSegmentAdjuster(double step) implements DeferralSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
