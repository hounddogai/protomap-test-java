package com.acme.finance.fpna.planversion.recorditem;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPlanVersionRecordAdjuster(double step) implements PlanVersionRecordAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PlanVersionRecord item, double value) {
        return Numbers.roundTo(value, step);
    }
}
