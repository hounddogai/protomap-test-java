package com.acme.finance.fpna.planversion.baseline;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBatchedPlanVersionNoticeAdjuster(double step) implements BatchedPlanVersionNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BatchedPlanVersionNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
