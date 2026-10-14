package com.acme.finance.closeops.journal.forecast;

import java.util.ArrayList;
import java.util.List;

public record JournalProposalLimitRangeRule(int min, int max) implements JournalProposalRule {
    @Override
    public List<String> check(JournalProposal item) {
        int value = item.getLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("limit %s is above %s", value, max));
        }
        return problems;
    }
}
