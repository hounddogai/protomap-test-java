package com.acme.finance.credit.covenant.rule;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CovenantAuditCodePrefixRule(String prefix) implements CovenantAuditRule {
    @Override
    public List<String> check(CovenantAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
