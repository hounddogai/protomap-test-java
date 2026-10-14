package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioClaimRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ScenarioClaimRequiredTitleRule rule = new ScenarioClaimRequiredTitleRule("scenario claim needs an entry");
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
