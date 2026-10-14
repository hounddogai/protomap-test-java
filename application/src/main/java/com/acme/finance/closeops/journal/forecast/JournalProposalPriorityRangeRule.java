package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record JournalProposalPriorityRangeRule(int min, int max) implements JournalProposalRule {
    @Override
    public List<String> check(JournalProposal item) {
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
