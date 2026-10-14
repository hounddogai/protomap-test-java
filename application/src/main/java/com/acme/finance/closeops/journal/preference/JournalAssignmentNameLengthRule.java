package com.acme.finance.closeops.journal.preference;

import java.util.ArrayList;
import java.util.List;

public record JournalAssignmentNameLengthRule(int maxLength) implements JournalAssignmentRule {
    @Override
    public List<String> check(JournalAssignment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
