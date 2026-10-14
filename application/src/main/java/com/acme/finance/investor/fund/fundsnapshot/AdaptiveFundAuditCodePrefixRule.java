package com.acme.finance.investor.fund.fundsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveFundAuditCodePrefixRule(String prefix) implements AdaptiveFundAuditRule {
    @Override
    public List<String> check(AdaptiveFundAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
