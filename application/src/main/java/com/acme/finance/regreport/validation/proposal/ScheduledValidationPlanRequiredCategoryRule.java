package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledValidationPlanRequiredCategoryRule(String message) implements ScheduledValidationPlanRule {
    @Override
    public List<String> check(ScheduledValidationPlan item) {
        if ("".equals(item.getCategory().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
