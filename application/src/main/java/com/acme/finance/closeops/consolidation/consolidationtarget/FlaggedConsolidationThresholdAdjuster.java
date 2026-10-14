package com.acme.finance.closeops.consolidation.consolidationtarget;

import com.acme.finance.kit.flags.Registry;

public record FlaggedConsolidationThresholdAdjuster(
        Registry flags,
        String flag,
        double percent) implements ConsolidationThresholdAdjuster {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ConsolidationThreshold item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
