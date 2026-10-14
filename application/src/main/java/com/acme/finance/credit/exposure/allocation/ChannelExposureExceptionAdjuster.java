package com.acme.finance.credit.exposure.allocation;

import java.util.Map;

public record ChannelExposureExceptionAdjuster(Map<String, Double> factors) implements ExposureExceptionFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ExposureException item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
