package com.acme.finance.fpna.variance.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualVarianceManifestAdjuster(double step) implements ManualVarianceManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualVarianceManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
