package com.acme.finance.investor.nav.review;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNavManifestAdjuster(double step) implements NavManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NavManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
