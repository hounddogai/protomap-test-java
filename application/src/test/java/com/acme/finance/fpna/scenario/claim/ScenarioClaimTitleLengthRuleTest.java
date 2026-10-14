package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioClaimTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ScenarioClaimTitleLengthRule rule = new ScenarioClaimTitleLengthRule(1000);
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
