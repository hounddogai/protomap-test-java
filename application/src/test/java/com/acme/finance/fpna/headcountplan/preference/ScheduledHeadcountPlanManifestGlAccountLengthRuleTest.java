package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanManifestGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        ScheduledHeadcountPlanManifestGlAccountLengthRule rule = new ScheduledHeadcountPlanManifestGlAccountLengthRule(255);
        ScheduledHeadcountPlanManifest item = ScheduledHeadcountPlanManifests.newScheduledHeadcountPlanManifest("x", "y");
        item.setGlAccount("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
