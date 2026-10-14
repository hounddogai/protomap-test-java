package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record TemplateMetricDescriptionLengthRule(int maxLength) implements TemplateMetricRule {
    @Override
    public List<String> check(TemplateMetric item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
