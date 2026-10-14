package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record RollingFilingMetricDescriptionLengthRule(int maxLength) implements RollingFilingMetricRule {
    @Override
    public List<String> check(RollingFilingMetric item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
