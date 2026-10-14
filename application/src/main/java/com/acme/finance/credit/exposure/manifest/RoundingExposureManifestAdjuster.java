package com.acme.finance.credit.exposure.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingExposureManifestAdjuster(double step) implements ExposureManifestAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ExposureManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
