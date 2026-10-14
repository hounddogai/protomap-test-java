package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateMetricCodeLengthRule(int maxLength) implements DefaultTemplateMetricRule {
    @Override
    public List<String> check(DefaultTemplateMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
