package com.acme.finance.leasing.renewal.renewalpolicy;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackRenewalPolicyAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackRenewalPolicyStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackRenewalPolicy item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
