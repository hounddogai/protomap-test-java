package com.acme.finance.regreport.validation.validationmapping;

import java.util.ArrayList;
import java.util.List;

public record SeasonalValidationDigestOwnerIdLengthRule(int maxLength) implements SeasonalValidationDigestRule {
    @Override
    public List<String> check(SeasonalValidationDigest item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
