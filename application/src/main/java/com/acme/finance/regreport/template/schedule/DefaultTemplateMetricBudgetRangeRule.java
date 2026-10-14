package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateMetricBudgetRangeRule(double min, double max) implements DefaultTemplateMetricRule {
    @Override
    public List<String> check(DefaultTemplateMetric item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
