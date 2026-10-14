package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRenewalPreferenceAdjuster(
        Registry flags,
        String flag,
        double percent) implements RenewalPreferenceModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RenewalPreference item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
