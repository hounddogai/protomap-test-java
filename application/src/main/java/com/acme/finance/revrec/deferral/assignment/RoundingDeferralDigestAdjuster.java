package com.acme.finance.revrec.deferral.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDeferralDigestAdjuster(double step) implements DeferralDigestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DeferralDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
