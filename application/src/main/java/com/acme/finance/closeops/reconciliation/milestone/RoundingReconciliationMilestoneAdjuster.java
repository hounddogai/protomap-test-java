package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationMilestoneAdjuster(double step) implements ReconciliationMilestoneModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationMilestone item, double value) {
        return Numbers.roundTo(value, step);
    }
}
