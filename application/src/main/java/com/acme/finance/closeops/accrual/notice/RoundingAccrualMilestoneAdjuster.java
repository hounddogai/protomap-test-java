package com.acme.finance.closeops.accrual.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAccrualMilestoneAdjuster(double step) implements AccrualMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AccrualMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
