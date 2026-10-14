package com.acme.finance.fpna.headcountplan.planbundle;

public record MinimumBatchedHeadcountPlanManifestAdjuster(
        double minimum) implements BatchedHeadcountPlanManifestModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedHeadcountPlanManifest item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
