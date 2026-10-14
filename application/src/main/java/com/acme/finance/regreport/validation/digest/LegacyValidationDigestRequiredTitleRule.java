package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record LegacyValidationDigestRequiredTitleRule(String message) implements LegacyValidationDigestRule {
    @Override
    public List<String> check(LegacyValidationDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
