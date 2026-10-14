package com.acme.finance.fpna.planversion.threshold;

public record CapPlanVersionNoticeAdjuster(double cap) implements PlanVersionNoticeFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PlanVersionNotice item, double value) {
        return Math.min(value, cap);
    }
}
