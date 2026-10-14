package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualLimitBreachProposalAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        ManualLimitBreachProposalAmountRangeRule rule = new ManualLimitBreachProposalAmountRangeRule(8.1, 3925.9);
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("x", "y");
        item.setAmount(3927.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
