package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationRollupTitleLengthRule(int maxLength) implements LegacyEliminationRollupRule {
    @Override
    public List<String> check(LegacyEliminationRollup item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
