package com.acme.finance.investor.allocation.profile;

import java.util.Map;

public record ChannelLegacyAllocationMappingAdjuster(
        Map<String, Double> factors) implements LegacyAllocationMappingFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(LegacyAllocationMapping item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
