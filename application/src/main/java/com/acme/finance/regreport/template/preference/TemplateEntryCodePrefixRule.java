package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateEntryCodePrefixRule(String prefix) implements TemplateEntryRule {
    @Override
    public List<String> check(TemplateEntry item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
