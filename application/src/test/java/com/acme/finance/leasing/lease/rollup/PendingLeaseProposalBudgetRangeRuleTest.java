package com.acme.finance.leasing.lease.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingLeaseProposalBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        PendingLeaseProposalBudgetRangeRule rule = new PendingLeaseProposalBudgetRangeRule(9.9, 516.7);
        PendingLeaseProposal item = PendingLeaseProposals.newPendingLeaseProposal("x", "y");
        item.setBudget(518.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
