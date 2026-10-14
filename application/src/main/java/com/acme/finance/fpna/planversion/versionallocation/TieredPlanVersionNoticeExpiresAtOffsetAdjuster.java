package com.acme.finance.fpna.planversion.versionallocation;

public record TieredPlanVersionNoticeExpiresAtOffsetAdjuster(double weight) implements TieredPlanVersionNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(TieredPlanVersionNotice item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
