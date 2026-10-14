package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import java.util.ArrayList;
import java.util.List;

public record LegacyReconciliationVarianceChecksumLengthRule(
        int maxLength) implements LegacyReconciliationVarianceRule {
    @Override
    public List<String> check(LegacyReconciliationVariance item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
