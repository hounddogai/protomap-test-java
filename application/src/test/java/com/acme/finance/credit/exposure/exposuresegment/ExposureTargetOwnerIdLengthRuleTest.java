package com.acme.finance.credit.exposure.exposuresegment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureTargetOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        ExposureTargetOwnerIdLengthRule rule = new ExposureTargetOwnerIdLengthRule(86400);
        ExposureTarget item = ExposureTargets.newExposureTarget("x", "y");
        item.setOwnerId("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
