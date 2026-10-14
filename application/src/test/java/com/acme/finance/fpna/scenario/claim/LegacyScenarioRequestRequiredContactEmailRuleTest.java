package com.acme.finance.fpna.scenario.claim;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyScenarioRequestRequiredContactEmailRuleTest {
    @Test
    void flagsABlankContactEmail() {
        LegacyScenarioRequestRequiredContactEmailRule rule = new LegacyScenarioRequestRequiredContactEmailRule("legacy scenario request needs an entry");
        LegacyScenarioRequest item = LegacyScenarioRequests.newLegacyScenarioRequest("", "");
        item.setContactEmail("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
