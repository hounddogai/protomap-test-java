package com.acme.finance.fpna.driver.snapshot;

import java.util.Map;

public record ChannelRollingDriverRequestAdjuster(Map<String, Double> factors) implements RollingDriverRequestStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RollingDriverRequest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
