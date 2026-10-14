package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public record CappedTemplateMetricGlAccountLengthRule(int maxLength) implements CappedTemplateMetricRule {
    @Override
    public List<String> check(CappedTemplateMetric item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
