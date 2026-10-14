package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record ManualReconciliationBaselineChecksumLengthRule(
        int maxLength) implements ManualReconciliationBaselineRule {
    @Override
    public List<String> check(ManualReconciliationBaseline item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
