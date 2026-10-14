package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationRuleSourceLengthRule(int maxLength) implements LenientReconciliationRuleRule {
    @Override
    public List<String> check(LenientReconciliationRule item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
