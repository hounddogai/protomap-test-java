package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;

public record ValidationVarianceRequiredSummaryRule(String message) implements ValidationVarianceRule {
    @Override
    public List<String> check(ValidationVariance item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
