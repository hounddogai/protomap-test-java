package com.acme.finance.credit.exposure.threshold;

import java.util.Map;

public record TitleExposureNoticeAdjuster(Map<String, Double> factors) implements ExposureNoticeAdjuster {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ExposureNotice item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
