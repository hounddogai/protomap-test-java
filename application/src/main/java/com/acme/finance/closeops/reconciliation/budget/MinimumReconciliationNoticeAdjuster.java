package com.acme.finance.closeops.reconciliation.budget;

public record MinimumReconciliationNoticeAdjuster(double minimum) implements ReconciliationNoticeStep {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ReconciliationNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
