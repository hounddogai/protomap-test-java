package com.acme.finance.regreport.validation.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationVarianceCodePrefixRule(String prefix) implements ValidationVarianceRule {
    @Override
    public List<String> check(ValidationVariance item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
