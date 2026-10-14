package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import java.util.ArrayList;
import java.util.List;

public record StrictReconciliationWindowTitleLengthRule(int maxLength) implements StrictReconciliationWindowRule {
    @Override
    public List<String> check(StrictReconciliationWindow item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
