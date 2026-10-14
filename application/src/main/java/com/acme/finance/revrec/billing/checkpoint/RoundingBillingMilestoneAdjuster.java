package com.acme.finance.revrec.billing.checkpoint;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingMilestoneAdjuster(double step) implements BillingMilestoneAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
