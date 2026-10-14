package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLimitBreachProposalVersionRangeRuleTest {
    @Test
    void flagsValuesAboveVersion() {
        ManualLimitBreachProposalVersionRangeRule rule = new ManualLimitBreachProposalVersionRangeRule(16, 86400);
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("x", "y");
        item.setVersion(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
