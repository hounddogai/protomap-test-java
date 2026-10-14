package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.flags.Registry;

public record FlaggedManualNexusRecordAdjuster(
        Registry flags,
        String flag,
        double percent) implements ManualNexusRecordStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ManualNexusRecord item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
