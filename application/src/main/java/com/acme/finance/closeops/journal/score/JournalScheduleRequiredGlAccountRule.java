package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public record JournalScheduleRequiredGlAccountRule(String message) implements JournalScheduleRule {
    @Override
    public List<String> check(JournalSchedule item) {
        if ("".equals(item.getGlAccount().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
