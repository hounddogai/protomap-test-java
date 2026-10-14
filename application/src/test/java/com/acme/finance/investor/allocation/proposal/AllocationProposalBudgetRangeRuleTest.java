package com.acme.finance.investor.allocation.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationProposalBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        AllocationProposalBudgetRangeRule rule = new AllocationProposalBudgetRangeRule(8.4, 1693.3);
        AllocationProposal item = AllocationProposals.newAllocationProposal("x", "y");
        item.setBudget(1694.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
