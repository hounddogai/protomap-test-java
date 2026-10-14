package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RenewalTemplateCodePrefixRule(String prefix) implements RenewalTemplateRule {
    @Override
    public List<String> check(RenewalTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
