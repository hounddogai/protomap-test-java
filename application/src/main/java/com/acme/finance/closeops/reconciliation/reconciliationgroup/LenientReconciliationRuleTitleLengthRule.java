package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationRuleTitleLengthRule(int maxLength) implements LenientReconciliationRuleRule {
    @Override
    public List<String> check(LenientReconciliationRule item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
