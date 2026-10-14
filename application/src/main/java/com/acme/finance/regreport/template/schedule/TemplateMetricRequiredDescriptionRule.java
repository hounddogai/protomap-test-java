package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record TemplateMetricRequiredDescriptionRule(String message) implements TemplateMetricRule {
    @Override
    public List<String> check(TemplateMetric item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
