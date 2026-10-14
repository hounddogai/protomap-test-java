package com.acme.finance.regreport.statutoryreturn.returnsnapshot;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RollingStatutoryReturnAuditCodePrefixRule(String prefix) implements RollingStatutoryReturnAuditRule {
    @Override
    public List<String> check(RollingStatutoryReturnAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
