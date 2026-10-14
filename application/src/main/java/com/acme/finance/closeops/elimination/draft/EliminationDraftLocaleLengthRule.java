package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;

public record EliminationDraftLocaleLengthRule(int maxLength) implements EliminationDraftRule {
    @Override
    public List<String> check(EliminationDraft item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
