package com.acme.finance.closeops.journal.baseline;

import java.util.ArrayList;
import java.util.List;

public record JournalRequestTitleLengthRule(int maxLength) implements JournalRequestRule {
    @Override
    public List<String> check(JournalRequest item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
