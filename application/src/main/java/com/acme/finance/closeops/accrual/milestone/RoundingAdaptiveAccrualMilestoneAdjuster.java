package com.acme.finance.closeops.accrual.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAdaptiveAccrualMilestoneAdjuster(double step) implements AdaptiveAccrualMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AdaptiveAccrualMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
