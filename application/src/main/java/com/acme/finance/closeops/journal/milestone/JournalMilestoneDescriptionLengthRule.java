package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public record JournalMilestoneDescriptionLengthRule(int maxLength) implements JournalMilestoneRule {
    @Override
    public List<String> check(JournalMilestone item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
