package com.acme.finance.credit.limitbreach.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualLimitBreachProposalGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ManualLimitBreachProposalGlAccountLengthRule rule = new ManualLimitBreachProposalGlAccountLengthRule(120);
        ManualLimitBreachProposal item = ManualLimitBreachProposals.newManualLimitBreachProposal("x", "y");
        item.setGlAccount("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
