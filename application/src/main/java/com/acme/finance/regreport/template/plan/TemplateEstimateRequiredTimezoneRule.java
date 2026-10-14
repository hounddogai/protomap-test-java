package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public record TemplateEstimateRequiredTimezoneRule(String message) implements TemplateEstimateRule {
    @Override
    public List<String> check(TemplateEstimate item) {
        if ("".equals(item.getTimezone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
