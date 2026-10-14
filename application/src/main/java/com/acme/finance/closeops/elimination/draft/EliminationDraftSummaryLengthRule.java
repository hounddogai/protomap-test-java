package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record EliminationDraftSummaryLengthRule(int maxLength) implements EliminationDraftRule {
    @Override
    public List<String> check(EliminationDraft item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
