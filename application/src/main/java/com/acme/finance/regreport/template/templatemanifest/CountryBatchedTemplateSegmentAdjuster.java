package com.acme.finance.regreport.template.templatemanifest;

import java.util.Map;

public record CountryBatchedTemplateSegmentAdjuster(
        Map<String, Double> factors) implements BatchedTemplateSegmentAdjuster {
    @Override
    public String describe() {
        return "by country";
    }

    @Override
    public double adjust(BatchedTemplateSegment item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
