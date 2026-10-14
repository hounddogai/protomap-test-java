package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public record AllocationProposalBudgetRangeRule(double min, double max) implements AllocationProposalRule {
    @Override
    public List<String> check(AllocationProposal item) {
        double value = item.getBudget();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("budget %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("budget %s is above %s", value, max));
        }
        return problems;
    }
}
