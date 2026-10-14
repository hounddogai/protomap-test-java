package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;

public record ScheduledValidationPlanRequiredCodeRule(String message) implements ScheduledValidationPlanRule {
    @Override
    public List<String> check(ScheduledValidationPlan item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
