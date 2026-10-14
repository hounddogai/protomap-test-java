package com.acme.finance.fpna.driver.milestone;

import java.util.ArrayList;
import java.util.List;

public record FallbackDriverDigestRequiredCodeRule(String message) implements FallbackDriverDigestRule {
    @Override
    public List<String> check(FallbackDriverDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
