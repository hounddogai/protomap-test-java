package com.acme.finance.spendctl.policybreach.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record PolicyBreachAuditCodePrefixRule(String prefix) implements PolicyBreachAuditRule {
    @Override
    public List<String> check(PolicyBreachAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
