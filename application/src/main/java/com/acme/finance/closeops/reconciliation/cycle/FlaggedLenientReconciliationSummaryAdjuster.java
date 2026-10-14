package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientReconciliationSummaryAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientReconciliationSummaryFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientReconciliationSummary item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
