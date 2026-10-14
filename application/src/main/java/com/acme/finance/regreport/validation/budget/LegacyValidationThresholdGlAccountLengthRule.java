package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record LegacyValidationThresholdGlAccountLengthRule(int maxLength) implements LegacyValidationThresholdRule {
    @Override
    public List<String> check(LegacyValidationThreshold item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
