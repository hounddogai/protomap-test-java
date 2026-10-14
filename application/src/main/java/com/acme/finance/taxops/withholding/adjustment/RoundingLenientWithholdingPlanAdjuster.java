package com.acme.finance.taxops.withholding.adjustment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLenientWithholdingPlanAdjuster(double step) implements LenientWithholdingPlanFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LenientWithholdingPlan item, double value) {
        return Numbers.roundTo(value, step);
    }
}
