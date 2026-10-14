package com.acme.finance.closeops.journal.agreement;

import java.util.ArrayList;
import java.util.List;

public record RegionalJournalPolicyPriorityRangeRule(int min, int max) implements RegionalJournalPolicyRule {
    @Override
    public List<String> check(RegionalJournalPolicy item) {
        int value = item.getPriority();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("priority %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("priority %s is above %s", value, max));
        }
        return problems;
    }
}
