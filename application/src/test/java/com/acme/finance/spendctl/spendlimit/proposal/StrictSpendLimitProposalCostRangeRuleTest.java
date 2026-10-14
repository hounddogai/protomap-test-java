package com.acme.finance.spendctl.spendlimit.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSpendLimitProposalCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        StrictSpendLimitProposalCostRangeRule rule = new StrictSpendLimitProposalCostRangeRule(6.8, 2689.8);
        StrictSpendLimitProposal item = StrictSpendLimitProposals.newStrictSpendLimitProposal("x", "y");
        item.setCost(2691.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
