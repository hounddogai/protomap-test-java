package com.acme.finance.leasing.renewal.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RenewalExceptionCodePrefixRule(String prefix) implements RenewalExceptionRule {
    @Override
    public List<String> check(RenewalException item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
