package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledCreditLineManifestLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        ScheduledCreditLineManifestLimitRangeRule rule = new ScheduledCreditLineManifestLimitRangeRule(64, 3600);
        ScheduledCreditLineManifest item = ScheduledCreditLineManifests.newScheduledCreditLineManifest("x", "y");
        item.setLimit(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
