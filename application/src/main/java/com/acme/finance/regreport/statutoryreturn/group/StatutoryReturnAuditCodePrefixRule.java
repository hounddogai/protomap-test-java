package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record StatutoryReturnAuditCodePrefixRule(String prefix) implements StatutoryReturnAuditRule {
    @Override
    public List<String> check(StatutoryReturnAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
