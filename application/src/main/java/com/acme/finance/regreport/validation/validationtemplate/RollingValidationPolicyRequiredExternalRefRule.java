package com.acme.finance.regreport.validation.validationtemplate;

import java.util.ArrayList;
import java.util.List;

public record RollingValidationPolicyRequiredExternalRefRule(String message) implements RollingValidationPolicyRule {
    @Override
    public List<String> check(RollingValidationPolicy item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
