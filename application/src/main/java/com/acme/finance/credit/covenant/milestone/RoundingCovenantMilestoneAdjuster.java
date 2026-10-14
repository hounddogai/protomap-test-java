package com.acme.finance.credit.covenant.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCovenantMilestoneAdjuster(double step) implements CovenantMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CovenantMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
