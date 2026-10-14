package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLimitBreachMilestoneAdjuster(double step) implements LimitBreachMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LimitBreachMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
