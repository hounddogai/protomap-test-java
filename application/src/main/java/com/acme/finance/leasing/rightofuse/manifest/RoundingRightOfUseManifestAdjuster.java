package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRightOfUseManifestAdjuster(double step) implements RightOfUseManifestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RightOfUseManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
