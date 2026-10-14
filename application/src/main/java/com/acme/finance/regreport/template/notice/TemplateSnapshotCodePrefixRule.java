package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateSnapshotCodePrefixRule(String prefix) implements TemplateSnapshotRule {
    @Override
    public List<String> check(TemplateSnapshot item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
