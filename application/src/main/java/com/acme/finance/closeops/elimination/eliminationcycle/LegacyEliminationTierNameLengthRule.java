package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationTierNameLengthRule(int maxLength) implements LegacyEliminationTierRule {
    @Override
    public List<String> check(LegacyEliminationTier item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
