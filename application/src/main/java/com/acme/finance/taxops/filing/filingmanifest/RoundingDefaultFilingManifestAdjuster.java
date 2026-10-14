package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingDefaultFilingManifestAdjuster(double step) implements DefaultFilingManifestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(DefaultFilingManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
