package com.acme.finance.fpna.headcountplan.planbundle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedHeadcountPlanManifestAdjuster(
        double step) implements BatchedHeadcountPlanManifestModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedHeadcountPlanManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
