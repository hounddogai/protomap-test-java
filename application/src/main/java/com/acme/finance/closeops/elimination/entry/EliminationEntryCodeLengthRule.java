package com.acme.finance.closeops.elimination.entry;

import java.util.ArrayList;
import java.util.List;

public record EliminationEntryCodeLengthRule(int maxLength) implements EliminationEntryRule {
    @Override
    public List<String> check(EliminationEntry item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
