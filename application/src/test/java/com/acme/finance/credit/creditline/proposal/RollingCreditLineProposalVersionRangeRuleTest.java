package com.acme.finance.credit.creditline.proposal;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingCreditLineProposalVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        RollingCreditLineProposalVersionRangeRule rule = new RollingCreditLineProposalVersionRangeRule(64, 80);
        RollingCreditLineProposal item = RollingCreditLineProposals.newRollingCreditLineProposal("x", "y");
        item.setVersion(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
