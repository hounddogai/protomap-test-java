package com.acme.finance.fpna.planversion.threshold;

public record PercentPlanVersionNoticeAdjuster(double percent) implements PlanVersionNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PlanVersionNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
