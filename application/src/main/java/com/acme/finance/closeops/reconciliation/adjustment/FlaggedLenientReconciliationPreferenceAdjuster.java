package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientReconciliationPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientReconciliationPreferenceAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientReconciliationPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
