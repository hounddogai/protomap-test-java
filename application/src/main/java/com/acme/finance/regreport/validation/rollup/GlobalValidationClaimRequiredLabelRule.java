package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;

public record GlobalValidationClaimRequiredLabelRule(String message) implements GlobalValidationClaimRule {
    @Override
    public List<String> check(GlobalValidationClaim item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
