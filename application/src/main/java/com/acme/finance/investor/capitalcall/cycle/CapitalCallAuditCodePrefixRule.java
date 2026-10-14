package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CapitalCallAuditCodePrefixRule(String prefix) implements CapitalCallAuditRule {
    @Override
    public List<String> check(CapitalCallAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
