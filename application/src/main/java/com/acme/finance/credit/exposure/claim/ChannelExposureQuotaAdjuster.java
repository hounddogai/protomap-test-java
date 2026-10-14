package com.acme.finance.credit.exposure.claim;

import java.util.Map;

public record ChannelExposureQuotaAdjuster(Map<String, Double> factors) implements ExposureQuotaModifier {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ExposureQuota item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
