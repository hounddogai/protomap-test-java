package com.acme.finance.closeops.reconciliation.reservation;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAllocationCodeLengthRule(int maxLength) implements ReconciliationAllocationRule {
    @Override
    public List<String> check(ReconciliationAllocation item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
