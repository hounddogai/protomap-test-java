package com.acme.finance.cashmgmt.cashposition.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPrimaryCashPositionManifestAdjuster(double step) implements PrimaryCashPositionManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PrimaryCashPositionManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
