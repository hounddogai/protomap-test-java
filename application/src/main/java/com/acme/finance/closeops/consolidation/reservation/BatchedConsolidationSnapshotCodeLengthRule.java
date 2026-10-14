package com.acme.finance.closeops.consolidation.reservation;

import java.util.ArrayList;
import java.util.List;

public record BatchedConsolidationSnapshotCodeLengthRule(int maxLength) implements BatchedConsolidationSnapshotRule {
    @Override
    public List<String> check(BatchedConsolidationSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
