package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CreditLineAuditCodePrefixRule(String prefix) implements CreditLineAuditRule {
    @Override
    public List<String> check(CreditLineAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
