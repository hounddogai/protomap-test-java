package com.acme.finance.credit.exposure.overrideitem;

import java.util.Map;

public record LocaleExposureTemplateAdjuster(Map<String, Double> factors) implements ExposureTemplateAdjuster {
    @Override
    public String describe() {
        return "by locale";
    }

    @Override
    public double adjust(ExposureTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
