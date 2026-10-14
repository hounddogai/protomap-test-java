package com.acme.finance.closeops.journal.tier;

import java.util.ArrayList;
import java.util.List;

public record JournalTierCodeLengthRule(int maxLength) implements JournalTierRule {
    @Override
    public List<String> check(JournalTier item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
