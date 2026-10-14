package com.acme.finance.closeops.journal.target;

import java.util.ArrayList;
import java.util.List;

public record JournalTargetContactEmailLengthRule(int maxLength) implements JournalTargetRule {
    @Override
    public List<String> check(JournalTarget item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
