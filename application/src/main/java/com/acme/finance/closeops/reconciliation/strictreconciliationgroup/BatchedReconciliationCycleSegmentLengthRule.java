package com.acme.finance.closeops.reconciliation.strictreconciliationgroup;

import java.util.ArrayList;
import java.util.List;

public record BatchedReconciliationCycleSegmentLengthRule(int maxLength) implements BatchedReconciliationCycleRule {
    @Override
    public List<String> check(BatchedReconciliationCycle item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
