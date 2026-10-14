package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ValidationMilestoneRequiredNameRule(String message) implements ValidationMilestoneRule {
    @Override
    public List<String> check(ValidationMilestone item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
