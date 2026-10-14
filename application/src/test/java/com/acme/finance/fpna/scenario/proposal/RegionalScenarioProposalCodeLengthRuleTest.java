package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalScenarioProposalCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RegionalScenarioProposalCodeLengthRule rule = new RegionalScenarioProposalCodeLengthRule(120);
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
