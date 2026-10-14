package com.acme.finance.closeops.reconciliation.budget;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReconciliationNoticeAdjuster(double step) implements ReconciliationNoticeStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReconciliationNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
