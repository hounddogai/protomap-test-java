package com.acme.finance.regreport.template.templatemanifest;

import java.util.Map;

public record TitleScheduledTemplateManifestAdjuster(
        Map<String, Double> factors) implements ScheduledTemplateManifestStep {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(ScheduledTemplateManifest item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
