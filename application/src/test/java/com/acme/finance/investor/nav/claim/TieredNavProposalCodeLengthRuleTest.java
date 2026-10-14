package com.acme.finance.investor.nav.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredNavProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        TieredNavProposalCodeLengthRule rule = new TieredNavProposalCodeLengthRule(1000);
        TieredNavProposal item = TieredNavProposals.newTieredNavProposal("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
