package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateWindowCodePrefixRule(String prefix) implements TemplateWindowRule {
    @Override
    public List<String> check(TemplateWindow item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
