package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ProvisionAuditCodePrefixRule(String prefix) implements ProvisionAuditRule {
    @Override
    public List<String> check(ProvisionAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
