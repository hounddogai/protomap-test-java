package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record GlobalLimitBreachAuditCodePrefixRule(String prefix) implements GlobalLimitBreachAuditRule {
    @Override
    public List<String> check(GlobalLimitBreachAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
