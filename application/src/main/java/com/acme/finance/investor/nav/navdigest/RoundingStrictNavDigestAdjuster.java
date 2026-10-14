package com.acme.finance.investor.nav.navdigest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStrictNavDigestAdjuster(double step) implements StrictNavDigestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StrictNavDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
