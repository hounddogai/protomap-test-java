package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateMetricMaximumRangeRule(double min, double max) implements DefaultTemplateMetricRule {
    @Override
    public List<String> check(DefaultTemplateMetric item) {
        double value = item.getMaximum();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("maximum %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
