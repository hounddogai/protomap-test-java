package com.acme.finance.closeops.accrual.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedAdaptiveAccrualEntryAdjuster(
        Registry flags,
        String flag,
        double percent) implements AdaptiveAccrualEntryModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(AdaptiveAccrualEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
