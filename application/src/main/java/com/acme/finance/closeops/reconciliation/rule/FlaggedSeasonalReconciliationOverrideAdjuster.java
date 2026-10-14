package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedSeasonalReconciliationOverrideAdjuster(
        Registry flags,
        String flag,
        double percent) implements SeasonalReconciliationOverrideAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(SeasonalReconciliationOverride item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
