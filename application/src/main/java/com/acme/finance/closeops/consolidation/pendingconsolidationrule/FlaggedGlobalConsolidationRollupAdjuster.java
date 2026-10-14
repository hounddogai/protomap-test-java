package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import com.acme.finance.kit.flags.Registry;

public record FlaggedGlobalConsolidationRollupAdjuster(
        Registry flags,
        String flag,
        double percent) implements GlobalConsolidationRollupModifier {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(GlobalConsolidationRollup item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
