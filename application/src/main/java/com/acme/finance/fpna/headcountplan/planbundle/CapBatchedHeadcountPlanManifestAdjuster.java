package com.acme.finance.fpna.headcountplan.planbundle;

public record CapBatchedHeadcountPlanManifestAdjuster(double cap) implements BatchedHeadcountPlanManifestModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedHeadcountPlanManifest item, double value) {
        return Math.min(value, cap);
    }
}
