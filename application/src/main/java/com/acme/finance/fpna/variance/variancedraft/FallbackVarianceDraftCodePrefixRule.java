package com.acme.finance.fpna.variance.variancedraft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackVarianceDraftCodePrefixRule(String prefix) implements FallbackVarianceDraftRule {
    @Override
    public List<String> check(FallbackVarianceDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
