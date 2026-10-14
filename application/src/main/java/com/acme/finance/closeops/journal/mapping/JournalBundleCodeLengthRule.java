package com.acme.finance.closeops.journal.mapping;

import java.util.ArrayList;
import java.util.List;

public record JournalBundleCodeLengthRule(int maxLength) implements JournalBundleRule {
    @Override
    public List<String> check(JournalBundle item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
