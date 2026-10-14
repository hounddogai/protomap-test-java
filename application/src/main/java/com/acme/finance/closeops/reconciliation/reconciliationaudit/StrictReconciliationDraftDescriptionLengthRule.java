package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record StrictReconciliationDraftDescriptionLengthRule(int maxLength) implements StrictReconciliationDraftRule {
    @Override
    public List<String> check(StrictReconciliationDraft item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
