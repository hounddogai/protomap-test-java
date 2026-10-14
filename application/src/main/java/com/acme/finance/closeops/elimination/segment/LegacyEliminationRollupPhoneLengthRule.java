package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationRollupPhoneLengthRule(int maxLength) implements LegacyEliminationRollupRule {
    @Override
    public List<String> check(LegacyEliminationRollup item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
