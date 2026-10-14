package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record LegacyValidationThresholdRequiredGlAccountRule(String message) implements LegacyValidationThresholdRule {
    @Override
    public List<String> check(LegacyValidationThreshold item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
