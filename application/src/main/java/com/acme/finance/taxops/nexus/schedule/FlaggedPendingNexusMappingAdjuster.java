package com.acme.finance.taxops.nexus.schedule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedPendingNexusMappingAdjuster(
        Registry flags,
        String flag,
        double percent) implements PendingNexusMappingStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(PendingNexusMapping item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
