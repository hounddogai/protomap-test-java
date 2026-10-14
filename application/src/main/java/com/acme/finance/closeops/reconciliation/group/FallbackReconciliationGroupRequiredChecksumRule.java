package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationGroupRequiredChecksumRule(
        String message) implements FallbackReconciliationGroupRule {
    @Override
    public List<String> check(FallbackReconciliationGroup item) {
        if ("".equals(item.getChecksum().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
