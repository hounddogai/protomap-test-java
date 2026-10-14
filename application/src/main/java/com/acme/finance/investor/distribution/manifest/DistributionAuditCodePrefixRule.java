package com.acme.finance.investor.distribution.manifest;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record DistributionAuditCodePrefixRule(String prefix) implements DistributionAuditRule {
    @Override
    public List<String> check(DistributionAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
