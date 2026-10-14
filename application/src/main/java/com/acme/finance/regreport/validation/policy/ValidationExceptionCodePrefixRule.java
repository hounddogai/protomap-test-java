package com.acme.finance.regreport.validation.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationExceptionCodePrefixRule(String prefix) implements ValidationExceptionRule {
    @Override
    public List<String> check(ValidationException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
