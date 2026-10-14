package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationPolicyRequiredLabelRule(String message) implements RollingValidationPolicyRule {
    @Override
    public List<String> check(RollingValidationPolicy item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
