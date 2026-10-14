package com.acme.finance.regreport.validation.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationBundleCodePrefixRule(String prefix) implements ValidationBundleRule {
    @Override
    public List<String> check(ValidationBundle item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
