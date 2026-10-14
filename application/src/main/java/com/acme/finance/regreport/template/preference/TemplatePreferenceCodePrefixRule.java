package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplatePreferenceCodePrefixRule(String prefix) implements TemplatePreferenceRule {
    @Override
    public List<String> check(TemplatePreference item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
