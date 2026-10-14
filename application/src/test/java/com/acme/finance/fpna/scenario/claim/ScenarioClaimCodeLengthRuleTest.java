package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioClaimCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScenarioClaimCodeLengthRule rule = new ScenarioClaimCodeLengthRule(1000);
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
