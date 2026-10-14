package com.acme.finance.regreport.validation.digest;

import java.util.ArrayList;
import java.util.List;

public record LegacyValidationDigestCodeLengthRule(int maxLength) implements LegacyValidationDigestRule {
    @Override
    public List<String> check(LegacyValidationDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
