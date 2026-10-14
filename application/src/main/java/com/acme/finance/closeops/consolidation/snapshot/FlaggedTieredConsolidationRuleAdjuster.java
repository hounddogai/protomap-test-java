package com.acme.finance.closeops.consolidation.snapshot;

import com.acme.finance.kit.flags.Registry;

public record FlaggedTieredConsolidationRuleAdjuster(
        Registry flags,
        String flag,
        double percent) implements TieredConsolidationRuleFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(TieredConsolidationRule item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
