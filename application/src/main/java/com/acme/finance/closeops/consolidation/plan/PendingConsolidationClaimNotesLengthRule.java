package com.acme.finance.closeops.consolidation.plan;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationClaimNotesLengthRule(int maxLength) implements PendingConsolidationClaimRule {
    @Override
    public List<String> check(PendingConsolidationClaim item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
