package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.flags.Registry;

public record FlaggedConsolidationEntryAdjuster(
        Registry flags,
        String flag,
        double percent) implements ConsolidationEntryFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ConsolidationEntry item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
