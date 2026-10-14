package com.acme.finance.regreport.template.schedule;

import java.util.Map;

public record SegmentCappedTemplateMetricAdjuster(Map<String, Double> factors) implements CappedTemplateMetricFactor {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(CappedTemplateMetric item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
