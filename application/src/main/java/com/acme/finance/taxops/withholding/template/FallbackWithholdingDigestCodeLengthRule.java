package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingDigestCodeLengthRule(int maxLength) implements FallbackWithholdingDigestRule {
    @Override
    public List<String> check(FallbackWithholdingDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
