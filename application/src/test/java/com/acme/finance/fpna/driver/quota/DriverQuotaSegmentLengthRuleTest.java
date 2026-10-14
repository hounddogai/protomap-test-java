package com.acme.finance.fpna.driver.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DriverQuotaSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        DriverQuotaSegmentLengthRule rule = new DriverQuotaSegmentLengthRule(32);
        DriverQuota item = DriverQuotas.newDriverQuota("x", "y");
        item.setSegment("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
