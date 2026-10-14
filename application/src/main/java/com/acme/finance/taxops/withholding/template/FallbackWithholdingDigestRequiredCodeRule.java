package com.acme.finance.taxops.withholding.template;

import java.util.ArrayList;
import java.util.List;

public record FallbackWithholdingDigestRequiredCodeRule(String message) implements FallbackWithholdingDigestRule {
    @Override
    public List<String> check(FallbackWithholdingDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
