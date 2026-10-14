package com.acme.finance.closeops.elimination.segment;

import java.util.ArrayList;
import java.util.List;

public record LegacyEliminationRollupCodeLengthRule(int maxLength) implements LegacyEliminationRollupRule {
    @Override
    public List<String> check(LegacyEliminationRollup item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
