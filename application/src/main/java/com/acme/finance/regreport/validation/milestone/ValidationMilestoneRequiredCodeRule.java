package com.acme.finance.regreport.validation.milestone;

import java.util.ArrayList;
import java.util.List;

public record ValidationMilestoneRequiredCodeRule(String message) implements ValidationMilestoneRule {
    @Override
    public List<String> check(ValidationMilestone item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
