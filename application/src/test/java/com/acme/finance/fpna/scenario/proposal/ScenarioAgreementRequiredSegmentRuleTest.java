package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAgreementRequiredSegmentRuleTest {
    @Test
    void flagsABlankSegment() {
        ScenarioAgreementRequiredSegmentRule rule = new ScenarioAgreementRequiredSegmentRule("scenario agreement needs an entry");
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("", "");
        item.setSegment("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
