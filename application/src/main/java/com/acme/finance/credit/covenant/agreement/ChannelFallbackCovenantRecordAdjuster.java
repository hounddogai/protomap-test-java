package com.acme.finance.credit.covenant.agreement;

import java.util.Map;

public record ChannelFallbackCovenantRecordAdjuster(Map<String, Double> factors) implements FallbackCovenantRecordStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(FallbackCovenantRecord item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
