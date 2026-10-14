package com.acme.finance.closeops.consolidation.pendingconsolidationrule;

import java.util.ArrayList;
import java.util.List;

public record GlobalConsolidationRollupNotesLengthRule(int maxLength) implements GlobalConsolidationRollupRule {
    @Override
    public List<String> check(GlobalConsolidationRollup item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
