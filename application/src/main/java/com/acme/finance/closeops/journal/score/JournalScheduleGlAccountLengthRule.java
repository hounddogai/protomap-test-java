package com.acme.finance.closeops.journal.score;

import java.util.ArrayList;
import java.util.List;

public record JournalScheduleGlAccountLengthRule(int maxLength) implements JournalScheduleRule {
    @Override
    public List<String> check(JournalSchedule item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
