package com.acme.finance.taxops.filing.adjustment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingAuditCodePrefixRule(String prefix) implements FilingAuditRule {
    @Override
    public List<String> check(FilingAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
