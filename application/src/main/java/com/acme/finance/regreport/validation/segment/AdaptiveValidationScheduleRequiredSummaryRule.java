package com.acme.finance.regreport.validation.segment;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveValidationScheduleRequiredSummaryRule(String message) implements AdaptiveValidationScheduleRule {
    @Override
    public List<String> check(AdaptiveValidationSchedule item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
