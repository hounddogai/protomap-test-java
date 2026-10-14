package com.acme.finance.closeops.consolidation.review;

import java.util.ArrayList;
import java.util.List;

public record TieredConsolidationExceptionNotesLengthRule(int maxLength) implements TieredConsolidationExceptionRule {
    @Override
    public List<String> check(TieredConsolidationException item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
