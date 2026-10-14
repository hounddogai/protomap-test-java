package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PendingTemplateDraftCodePrefixRule(String prefix) implements PendingTemplateDraftRule {
    @Override
    public List<String> check(PendingTemplateDraft item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
