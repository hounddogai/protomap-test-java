package com.acme.finance.fpna.scenario.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScenarioDigestRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        ScenarioDigestRequiredChannelRule rule = new ScenarioDigestRequiredChannelRule("scenario digest needs an entry");
        ScenarioDigest item = ScenarioDigests.newScenarioDigest("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
