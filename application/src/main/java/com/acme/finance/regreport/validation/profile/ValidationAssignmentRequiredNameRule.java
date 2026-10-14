package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;

public record ValidationAssignmentRequiredNameRule(String message) implements ValidationAssignmentRule {
    @Override
    public List<String> check(ValidationAssignment item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
