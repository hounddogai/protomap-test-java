package com.acme.finance.regreport.validation.profile;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationProfileCodePrefixRule(String prefix) implements ValidationProfileRule {
    @Override
    public List<String> check(ValidationProfile item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
