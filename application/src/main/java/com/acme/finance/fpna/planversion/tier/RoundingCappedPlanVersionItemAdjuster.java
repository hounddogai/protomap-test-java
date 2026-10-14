package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCappedPlanVersionItemAdjuster(double step) implements CappedPlanVersionItemFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CappedPlanVersionItem item, double value) {
        return Numbers.roundTo(value, step);
    }
}
