package com.acme.finance.fpna.planversion.versionthreshold;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTieredPlanVersionThresholdAdjuster(double step) implements TieredPlanVersionThresholdFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TieredPlanVersionThreshold item, double value) {
        return Numbers.roundTo(value, step);
    }
}
