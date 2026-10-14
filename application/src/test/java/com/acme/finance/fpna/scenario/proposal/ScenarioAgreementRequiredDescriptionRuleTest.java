package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioAgreementRequiredDescriptionRuleTest {
    @Test
    void flagsABlankDescription() {
        ScenarioAgreementRequiredDescriptionRule rule = new ScenarioAgreementRequiredDescriptionRule("scenario agreement needs this field");
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("", "");
        item.setDescription("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
