package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateMetricRequiredRegionRule(String message) implements DefaultTemplateMetricRule {
    @Override
    public List<String> check(DefaultTemplateMetric item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
