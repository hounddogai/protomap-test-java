package com.acme.finance.fpna.headcountplan.planbundle;

public record FallbackHeadcountPlanBundleBatchSizeOffsetAdjuster(
        double weight) implements FallbackHeadcountPlanBundleModifier {
    @Override
    public String describe() {
        return String.format("plus batch size times %s", weight);
    }

    @Override
    public double adjust(FallbackHeadcountPlanBundle item, double value) {
        return value + (double) item.getBatchSize() * weight;
    }
}
