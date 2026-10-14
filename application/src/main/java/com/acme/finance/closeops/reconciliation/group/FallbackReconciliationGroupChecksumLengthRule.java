package com.acme.finance.closeops.reconciliation.group;

import java.util.ArrayList;
import java.util.List;

public record FallbackReconciliationGroupChecksumLengthRule(int maxLength) implements FallbackReconciliationGroupRule {
    @Override
    public List<String> check(FallbackReconciliationGroup item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
