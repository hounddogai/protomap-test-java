package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingNavDigestAdjuster(double step) implements RollingNavDigestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingNavDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
