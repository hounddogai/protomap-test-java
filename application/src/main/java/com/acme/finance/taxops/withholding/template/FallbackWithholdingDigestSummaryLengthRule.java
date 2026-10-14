package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingDigestSummaryLengthRule(int maxLength) implements FallbackWithholdingDigestRule {
    @Override
    public List<String> check(FallbackWithholdingDigest item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
