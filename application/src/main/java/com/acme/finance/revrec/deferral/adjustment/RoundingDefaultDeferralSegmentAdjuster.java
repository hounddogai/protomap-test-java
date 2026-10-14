package com.acme.finance.revrec.deferral.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultDeferralSegmentAdjuster(double step) implements DefaultDeferralSegmentFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultDeferralSegment item, double value) {
        return Numbers.roundTo(value, step);
    }
}
