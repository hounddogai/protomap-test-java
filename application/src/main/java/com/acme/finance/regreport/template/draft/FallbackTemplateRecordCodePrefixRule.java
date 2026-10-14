package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FallbackTemplateRecordCodePrefixRule(String prefix) implements FallbackTemplateRecordRule {
    @Override
    public List<String> check(FallbackTemplateRecord item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
