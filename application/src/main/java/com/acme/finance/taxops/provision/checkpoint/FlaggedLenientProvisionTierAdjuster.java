package com.acme.finance.taxops.provision.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientProvisionTierAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientProvisionTierFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientProvisionTier item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
