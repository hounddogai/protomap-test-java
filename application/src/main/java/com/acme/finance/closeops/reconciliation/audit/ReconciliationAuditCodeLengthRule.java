package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAuditCodeLengthRule(int maxLength) implements ReconciliationAuditRule {
    @Override
    public List<String> check(ReconciliationAudit item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
