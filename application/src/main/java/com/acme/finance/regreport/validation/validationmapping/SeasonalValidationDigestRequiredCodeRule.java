package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalValidationDigestRequiredCodeRule(String message) implements SeasonalValidationDigestRule {
    @Override
    public List<String> check(SeasonalValidationDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
