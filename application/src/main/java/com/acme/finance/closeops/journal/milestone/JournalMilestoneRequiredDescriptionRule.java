package com.acme.finance.closeops.journal.milestone;

import java.util.ArrayList;
import java.util.List;

public record JournalMilestoneRequiredDescriptionRule(String message) implements JournalMilestoneRule {
    @Override
    public List<String> check(JournalMilestone item) {
        if ("".equals(item.getDescription().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
