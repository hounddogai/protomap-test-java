package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ManualReconciliationBaselineCodeLengthRule(int maxLength) implements ManualReconciliationBaselineRule {
    @Override
    public List<String> check(ManualReconciliationBaseline item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
