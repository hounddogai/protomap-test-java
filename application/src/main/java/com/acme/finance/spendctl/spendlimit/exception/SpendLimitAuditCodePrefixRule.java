package com.acme.finance.spendctl.spendlimit.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record SpendLimitAuditCodePrefixRule(String prefix) implements SpendLimitAuditRule {
    @Override
    public List<String> check(SpendLimitAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
