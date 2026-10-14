package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationCheckpointInvoiceRefLengthRule(
        int maxLength) implements CappedEliminationCheckpointRule {
    @Override
    public List<String> check(CappedEliminationCheckpoint item) {
        int size = item.getInvoiceRef().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("invoice ref is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
