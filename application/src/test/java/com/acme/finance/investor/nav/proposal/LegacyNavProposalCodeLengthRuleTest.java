package com.acme.finance.investor.nav.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyNavProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LegacyNavProposalCodeLengthRule rule = new LegacyNavProposalCodeLengthRule(255);
        LegacyNavProposal item = LegacyNavProposals.newLegacyNavProposal("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
