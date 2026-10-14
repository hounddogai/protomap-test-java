package com.acme.finance.closeops.reconciliation.bundle;

import java.util.ArrayList;
import java.util.List;

public record LenientReconciliationBaselineCodeLengthRule(int maxLength) implements LenientReconciliationBaselineRule {
    @Override
    public List<String> check(LenientReconciliationBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
