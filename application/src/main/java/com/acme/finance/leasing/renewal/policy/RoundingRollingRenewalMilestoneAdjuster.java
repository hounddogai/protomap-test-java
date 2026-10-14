package com.acme.finance.leasing.renewal.policy;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRollingRenewalMilestoneAdjuster(double step) implements RollingRenewalMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RollingRenewalMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
