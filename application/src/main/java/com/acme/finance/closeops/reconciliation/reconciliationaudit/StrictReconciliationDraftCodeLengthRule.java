package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record StrictReconciliationDraftCodeLengthRule(int maxLength) implements StrictReconciliationDraftRule {
    @Override
    public List<String> check(StrictReconciliationDraft item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
