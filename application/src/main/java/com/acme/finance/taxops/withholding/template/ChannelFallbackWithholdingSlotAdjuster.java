package com.acme.finance.taxops.withholding.template;

import java.util.Map;

public record ChannelFallbackWithholdingSlotAdjuster(
        Map<String, Double> factors) implements FallbackWithholdingSlotFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(FallbackWithholdingSlot item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
