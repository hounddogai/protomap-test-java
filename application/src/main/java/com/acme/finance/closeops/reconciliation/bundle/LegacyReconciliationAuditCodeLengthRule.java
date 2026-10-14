package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationAuditCodeLengthRule(int maxLength) implements LegacyReconciliationAuditRule {
    @Override
    public List<String> check(LegacyReconciliationAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
