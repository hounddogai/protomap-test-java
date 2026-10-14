package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingPendingCreditLineMilestoneAdjuster(double step) implements PendingCreditLineMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(PendingCreditLineMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
