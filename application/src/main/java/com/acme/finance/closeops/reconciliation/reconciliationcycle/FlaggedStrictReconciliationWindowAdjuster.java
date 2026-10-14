package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedStrictReconciliationWindowAdjuster(
        Registry flags,
        String flag,
        double percent) implements StrictReconciliationWindowAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(StrictReconciliationWindow item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
