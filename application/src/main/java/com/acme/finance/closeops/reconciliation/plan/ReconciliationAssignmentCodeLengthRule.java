package com.acme.finance.closeops.reconciliation.plan;

import java.util.ArrayList;
import java.util.List;

public record ReconciliationAssignmentCodeLengthRule(int maxLength) implements ReconciliationAssignmentRule {
    @Override
    public List<String> check(ReconciliationAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
