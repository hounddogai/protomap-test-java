package com.acme.finance.fpna.planversion.baseline;

public record CapBatchedPlanVersionNoticeAdjuster(double cap) implements BatchedPlanVersionNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(BatchedPlanVersionNotice item, double value) {
        return Math.min(value, cap);
    }
}
