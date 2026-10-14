package com.acme.finance.fpna.headcountplan.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingHeadcountPlanManifestAdjuster(double step) implements HeadcountPlanManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(HeadcountPlanManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
