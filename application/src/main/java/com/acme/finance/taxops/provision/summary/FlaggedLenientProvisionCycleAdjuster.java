package com.acme.finance.taxops.provision.summary;

import com.acme.finance.kit.flags.Registry;

public record FlaggedLenientProvisionCycleAdjuster(
        Registry flags,
        String flag,
        double percent) implements LenientProvisionCycleAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(LenientProvisionCycle item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
