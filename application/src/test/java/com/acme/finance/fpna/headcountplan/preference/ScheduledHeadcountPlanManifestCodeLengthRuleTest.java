package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanManifestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledHeadcountPlanManifestCodeLengthRule rule = new ScheduledHeadcountPlanManifestCodeLengthRule(64);
        ScheduledHeadcountPlanManifest item = ScheduledHeadcountPlanManifests.newScheduledHeadcountPlanManifest("x", "y");
        item.setCode("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
