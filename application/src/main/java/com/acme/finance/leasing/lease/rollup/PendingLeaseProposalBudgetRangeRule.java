package com.acme.finance.leasing.lease.rollup;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseProposalBudgetRangeRule(double min, double max) implements PendingLeaseProposalRule {
    @Override
    public List<String> check(PendingLeaseProposal item) {
        double value = item.getBudget();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("budget %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
