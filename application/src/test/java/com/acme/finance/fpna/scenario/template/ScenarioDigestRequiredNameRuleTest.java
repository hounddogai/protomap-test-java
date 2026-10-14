package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioDigestRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        ScenarioDigestRequiredNameRule rule = new ScenarioDigestRequiredNameRule("scenario digest needs an entry");
        ScenarioDigest item = ScenarioDigests.newScenarioDigest("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
