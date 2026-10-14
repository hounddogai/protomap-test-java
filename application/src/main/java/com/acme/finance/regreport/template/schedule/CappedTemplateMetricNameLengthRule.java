package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record CappedTemplateMetricNameLengthRule(int maxLength) implements CappedTemplateMetricRule {
    @Override
    public List<String> check(CappedTemplateMetric item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
