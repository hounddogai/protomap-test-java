package com.acme.finance.closeops.reconciliation.audit;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationPreferenceGlAccountLengthRule(int maxLength) implements ReconciliationPreferenceRule {
    @Override
    public List<String> check(ReconciliationPreference item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
