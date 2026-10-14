package com.acme.finance.closeops.reconciliation.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackReconciliationRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackReconciliationRequestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackReconciliationRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
