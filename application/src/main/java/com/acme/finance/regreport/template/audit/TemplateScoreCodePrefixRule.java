package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateScoreCodePrefixRule(String prefix) implements TemplateScoreRule {
    @Override
    public List<String> check(TemplateScore item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
