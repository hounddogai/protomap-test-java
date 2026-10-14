package com.acme.finance.fpna.planversion.request;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingManualPlanVersionBundleAdjuster(double step) implements ManualPlanVersionBundleAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ManualPlanVersionBundle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
