package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingDigestRequiredTitleRule(String message) implements FallbackWithholdingDigestRule {
    @Override
    public List<String> check(FallbackWithholdingDigest item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
