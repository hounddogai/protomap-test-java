package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionNoticeAdjuster(double step) implements PlanVersionNoticeFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
