package com.acme.finance.regreport.submission.milestone;

import java.util.Map;

public record SourceSubmissionTemplateAdjuster(Map<String, Double> factors) implements SubmissionTemplateModifier {
    @Override
    public String describe() {
        return "by source";
    }

    @Override
    public double adjust(SubmissionTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
