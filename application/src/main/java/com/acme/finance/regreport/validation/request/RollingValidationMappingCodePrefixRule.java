package com.acme.finance.regreport.validation.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingValidationMappingCodePrefixRule(String prefix) implements RollingValidationMappingRule {
    @Override
    public List<String> check(RollingValidationMapping item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
