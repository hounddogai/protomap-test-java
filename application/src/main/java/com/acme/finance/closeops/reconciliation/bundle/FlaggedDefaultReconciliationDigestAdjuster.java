package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.flags.Registry;

public record FlaggedDefaultReconciliationDigestAdjuster(
        Registry flags,
        String flag,
        double percent) implements DefaultReconciliationDigestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(DefaultReconciliationDigest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
