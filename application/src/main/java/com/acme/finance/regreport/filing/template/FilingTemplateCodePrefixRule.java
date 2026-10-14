package com.acme.finance.regreport.filing.template;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingTemplateCodePrefixRule(String prefix) implements FilingTemplateRule {
    @Override
    public List<String> check(FilingTemplate item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
