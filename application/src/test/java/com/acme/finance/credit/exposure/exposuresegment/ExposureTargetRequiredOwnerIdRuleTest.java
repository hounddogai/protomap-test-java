package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureTargetRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        ExposureTargetRequiredOwnerIdRule rule = new ExposureTargetRequiredOwnerIdRule("exposure target needs this field");
        ExposureTarget item = ExposureTargets.newExposureTarget("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
