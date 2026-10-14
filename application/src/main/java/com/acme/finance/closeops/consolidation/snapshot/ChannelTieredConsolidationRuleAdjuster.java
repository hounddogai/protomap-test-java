package com.acme.finance.closeops.consolidation.snapshot;

import java.util.Map;

public record ChannelTieredConsolidationRuleAdjuster(
        Map<String, Double> factors) implements TieredConsolidationRuleFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(TieredConsolidationRule item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
