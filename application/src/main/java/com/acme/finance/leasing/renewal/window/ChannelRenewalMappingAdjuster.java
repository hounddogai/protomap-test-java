package com.acme.finance.leasing.renewal.window;

import java.util.Map;

public record ChannelRenewalMappingAdjuster(Map<String, Double> factors) implements RenewalMappingModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RenewalMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
