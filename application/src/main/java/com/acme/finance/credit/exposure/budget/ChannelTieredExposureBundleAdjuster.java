package com.acme.finance.credit.exposure.budget;

import java.util.Map;

public record ChannelTieredExposureBundleAdjuster(Map<String, Double> factors) implements TieredExposureBundleStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(TieredExposureBundle item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
