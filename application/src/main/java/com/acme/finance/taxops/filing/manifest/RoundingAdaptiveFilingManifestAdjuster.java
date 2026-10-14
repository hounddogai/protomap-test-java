package com.acme.finance.taxops.filing.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveFilingManifestAdjuster(double step) implements AdaptiveFilingManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveFilingManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
