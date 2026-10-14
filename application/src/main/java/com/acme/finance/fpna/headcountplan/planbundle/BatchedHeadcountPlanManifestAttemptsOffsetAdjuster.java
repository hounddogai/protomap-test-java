package com.acme.finance.fpna.headcountplan.planbundle;

public record BatchedHeadcountPlanManifestAttemptsOffsetAdjuster(
        double weight) implements BatchedHeadcountPlanManifestModifier {
    @Override
    public String describe() {
        return String.format("plus attempts times %s", weight);
    }

    @Override
    public double adjust(BatchedHeadcountPlanManifest item, double value) {
        return value + (double) item.getAttempts() * weight;
    }
}
