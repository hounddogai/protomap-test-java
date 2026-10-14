package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.flags.Registry;

public record FlaggedCovenantPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements CovenantPreferenceStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(CovenantPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
