package com.acme.finance.taxops.nexus.threshold;

import com.acme.finance.kit.flags.Registry;

public record FlaggedRollingNexusRequestAdjuster(
        Registry flags,
        String flag,
        double percent) implements RollingNexusRequestFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(RollingNexusRequest item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
