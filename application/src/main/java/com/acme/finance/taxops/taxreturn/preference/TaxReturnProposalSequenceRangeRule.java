package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnProposalSequenceRangeRule(int min, int max) implements TaxReturnProposalRule {
    @Override
    public List<String> check(TaxReturnProposal item) {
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
