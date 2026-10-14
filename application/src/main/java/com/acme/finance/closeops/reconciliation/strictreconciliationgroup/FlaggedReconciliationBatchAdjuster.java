package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import com.acme.finance.kit.flags.Registry;

public record FlaggedReconciliationBatchAdjuster(
        Registry flags,
        String flag,
        double percent) implements ReconciliationBatchAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ReconciliationBatch item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
