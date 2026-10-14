package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationPolicyLabelLengthRule(int maxLength) implements RollingValidationPolicyRule {
    @Override
    public List<String> check(RollingValidationPolicy item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
