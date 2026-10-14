package com.acme.finance.leasing.amortization.audit;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AmortizationAuditCodePrefixRule(String prefix) implements AmortizationAuditRule {
    @Override
    public List<String> check(AmortizationAudit item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
