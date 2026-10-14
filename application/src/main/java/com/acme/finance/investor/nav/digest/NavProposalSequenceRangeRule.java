package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record NavProposalSequenceRangeRule(int min, int max) implements NavProposalRule {
    @Override
    public List<String> check(NavProposal item) {
        int value = item.getSequence();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("sequence %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("sequence %s is above %s", value, max));
        }
        return problems;
    }
}
