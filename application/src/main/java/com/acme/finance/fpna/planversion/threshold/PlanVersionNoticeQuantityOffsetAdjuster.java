package com.acme.finance.fpna.planversion.threshold;

public record PlanVersionNoticeQuantityOffsetAdjuster(double weight) implements PlanVersionNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus quantity times %s", weight);
    }

    @Override
    public double adjust(PlanVersionNotice item, double value) {
        return value + (double) item.getQuantity() * weight;
    }
}
