package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingDigestRequiredSummaryRule(String message) implements FallbackWithholdingDigestRule {
    @Override
    public List<String> check(FallbackWithholdingDigest item) {
        if ("".equals(item.getSummary().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
