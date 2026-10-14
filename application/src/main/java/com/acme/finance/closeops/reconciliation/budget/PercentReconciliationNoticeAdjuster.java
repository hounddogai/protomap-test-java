package com.acme.finance.closeops.reconciliation.budget;

public record PercentReconciliationNoticeAdjuster(double percent) implements ReconciliationNoticeStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ReconciliationNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
