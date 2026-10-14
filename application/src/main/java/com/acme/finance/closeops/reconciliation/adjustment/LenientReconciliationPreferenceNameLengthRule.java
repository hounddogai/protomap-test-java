package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationPreferenceNameLengthRule(
        int maxLength) implements LenientReconciliationPreferenceRule {
    @Override
    public List<String> check(LenientReconciliationPreference item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
