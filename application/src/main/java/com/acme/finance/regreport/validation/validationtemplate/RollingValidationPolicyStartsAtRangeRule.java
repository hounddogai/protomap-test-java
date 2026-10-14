package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationPolicyStartsAtRangeRule(int min, int max) implements RollingValidationPolicyRule {
    @Override
    public List<String> check(RollingValidationPolicy item) {
        int value = item.getStartsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("starts at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
