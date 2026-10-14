package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalValidationDigestNameLengthRule(int maxLength) implements SeasonalValidationDigestRule {
    @Override
    public List<String> check(SeasonalValidationDigest item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
