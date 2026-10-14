package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyScenarioRequestMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        LegacyScenarioRequestMarginRangeRule rule = new LegacyScenarioRequestMarginRangeRule(1.0, 761.0);
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("x", "y");
        item.setMargin(762.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
