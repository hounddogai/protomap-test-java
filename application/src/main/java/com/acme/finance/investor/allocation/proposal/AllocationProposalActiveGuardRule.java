package com.acme.finance.investor.allocation.proposal;

import java.util.ArrayList;
import java.util.List;

public record AllocationProposalActiveGuardRule(double limit) implements AllocationProposalRule {
    @Override
    public List<String> check(AllocationProposal item) {
        if (item.isActive() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while active", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
