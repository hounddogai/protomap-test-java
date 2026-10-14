package com.acme.finance.regreport.validation.budget;

import java.util.ArrayList;
import java.util.List;

public record LegacyValidationThresholdCodeLengthRule(int maxLength) implements LegacyValidationThresholdRule {
    @Override
    public List<String> check(LegacyValidationThreshold item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
