package com.acme.finance.closeops.reconciliation.adjustment;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationAdjustmentCodeLengthRule(
        int maxLength) implements FallbackReconciliationAdjustmentRule {
    @Override
    public List<String> check(FallbackReconciliationAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
