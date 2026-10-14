package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateRequestCodePrefixRule(String prefix) implements TemplateRequestRule {
    @Override
    public List<String> check(TemplateRequest item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
