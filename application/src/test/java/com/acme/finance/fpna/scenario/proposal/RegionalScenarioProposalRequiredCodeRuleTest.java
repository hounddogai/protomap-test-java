package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalScenarioProposalRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalScenarioProposalRequiredCodeRule rule = new RegionalScenarioProposalRequiredCodeRule("regional scenario proposal needs this field");
        RegionalScenarioProposal item = RegionalScenarioProposals.newRegionalScenarioProposal("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
