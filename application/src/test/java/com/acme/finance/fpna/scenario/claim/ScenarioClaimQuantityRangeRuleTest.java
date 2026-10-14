package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioClaimQuantityRangeRuleTest {
    @Test
    void flagsValuesAboveQuantity() {
        ScenarioClaimQuantityRangeRule rule = new ScenarioClaimQuantityRangeRule(255, 1000);
        ScenarioClaim item = ScenarioClaims.newScenarioClaim("x", "y");
        item.setQuantity(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
