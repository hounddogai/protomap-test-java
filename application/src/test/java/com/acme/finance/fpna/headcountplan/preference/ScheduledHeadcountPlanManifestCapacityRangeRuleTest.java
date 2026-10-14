package com.acme.finance.fpna.headcountplan.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledHeadcountPlanManifestCapacityRangeRuleTest {
    @Test
    void flagsValuesAboveCapacity() {
        ScheduledHeadcountPlanManifestCapacityRangeRule rule = new ScheduledHeadcountPlanManifestCapacityRangeRule(255, 255);
        ScheduledHeadcountPlanManifest item = ScheduledHeadcountPlanManifests.newScheduledHeadcountPlanManifest("x", "y");
        item.setCapacity(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
