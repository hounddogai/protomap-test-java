package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record CappedTemplateMetricRequiredGlAccountRule(String message) implements CappedTemplateMetricRule {
    @Override
    public List<String> check(CappedTemplateMetric item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
