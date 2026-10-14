package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ValidationMetricRequiredTitleRule(String message) implements ValidationMetricRule {
    @Override
    public List<String> check(ValidationMetric item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
