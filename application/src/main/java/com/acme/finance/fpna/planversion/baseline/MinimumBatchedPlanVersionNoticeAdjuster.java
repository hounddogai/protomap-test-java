package com.acme.finance.fpna.planversion.baseline;

public record MinimumBatchedPlanVersionNoticeAdjuster(double minimum) implements BatchedPlanVersionNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(BatchedPlanVersionNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
