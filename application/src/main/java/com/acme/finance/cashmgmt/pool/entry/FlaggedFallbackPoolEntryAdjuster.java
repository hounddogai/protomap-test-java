package com.acme.finance.cashmgmt.pool.entry;

import com.acme.finance.kit.flags.Registry;

public record FlaggedFallbackPoolEntryAdjuster(
        Registry flags,
        String flag,
        double percent) implements FallbackPoolEntryStep {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(FallbackPoolEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
