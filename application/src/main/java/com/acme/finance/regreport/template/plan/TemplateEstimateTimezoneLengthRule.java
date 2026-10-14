package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public record TemplateEstimateTimezoneLengthRule(int maxLength) implements TemplateEstimateRule {
    @Override
    public List<String> check(TemplateEstimate item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
