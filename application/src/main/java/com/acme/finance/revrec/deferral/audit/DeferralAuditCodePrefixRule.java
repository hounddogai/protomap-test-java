package com.acme.finance.revrec.deferral.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DeferralAuditCodePrefixRule(String prefix) implements DeferralAuditRule {
    @Override
    public List<String> check(DeferralAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
