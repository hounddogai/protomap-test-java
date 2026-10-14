package com.acme.finance.closeops.consolidation.review;

import java.util.Map;

public record ChannelTieredConsolidationExceptionAdjuster(
        Map<String, Double> factors) implements TieredConsolidationExceptionModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(TieredConsolidationException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
