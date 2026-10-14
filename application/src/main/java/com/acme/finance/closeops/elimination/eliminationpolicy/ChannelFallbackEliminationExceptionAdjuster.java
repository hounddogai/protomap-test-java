package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.Map;

public record ChannelFallbackEliminationExceptionAdjuster(
        Map<String, Double> factors) implements FallbackEliminationExceptionStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(FallbackEliminationException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
