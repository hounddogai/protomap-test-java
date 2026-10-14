package com.acme.finance.taxops.taxlot.preference;

import java.util.Map;

public record ChannelPrimaryTaxLotThresholdAdjuster(Map<String, Double> factors) implements PrimaryTaxLotThresholdStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PrimaryTaxLotThreshold item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
