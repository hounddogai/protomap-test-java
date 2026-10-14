package com.acme.finance.closeops.elimination.eliminationcycle;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationTierCodeLengthRule(int maxLength) implements LegacyEliminationTierRule {
    @Override
    public List<String> check(LegacyEliminationTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
