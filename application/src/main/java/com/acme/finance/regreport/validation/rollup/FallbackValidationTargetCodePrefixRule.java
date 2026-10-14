package com.acme.finance.regreport.validation.rollup;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackValidationTargetCodePrefixRule(String prefix) implements FallbackValidationTargetRule {
    @Override
    public List<String> check(FallbackValidationTarget item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
