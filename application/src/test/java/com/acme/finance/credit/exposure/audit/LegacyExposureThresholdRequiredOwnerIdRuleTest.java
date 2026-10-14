package com.acme.finance.credit.exposure.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyExposureThresholdRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        LegacyExposureThresholdRequiredOwnerIdRule rule = new LegacyExposureThresholdRequiredOwnerIdRule("legacy exposure threshold needs an entry");
        LegacyExposureThreshold item = LegacyExposureThresholds.newLegacyExposureThreshold("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
