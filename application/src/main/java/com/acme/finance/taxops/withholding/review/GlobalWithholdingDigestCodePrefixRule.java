package com.acme.finance.taxops.withholding.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalWithholdingDigestCodePrefixRule(String prefix) implements GlobalWithholdingDigestRule {
    @Override
    public List<String> check(GlobalWithholdingDigest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
