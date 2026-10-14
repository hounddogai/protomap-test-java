package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScenarioRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LegacyScenarioRequestRequiredCodeRule rule = new LegacyScenarioRequestRequiredCodeRule("legacy scenario request needs a value");
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
