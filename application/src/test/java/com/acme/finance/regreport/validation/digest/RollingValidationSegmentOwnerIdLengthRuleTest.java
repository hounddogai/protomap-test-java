package com.acme.finance.regreport.validation.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RollingValidationSegmentOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        RollingValidationSegmentOwnerIdLengthRule rule = new RollingValidationSegmentOwnerIdLengthRule(16);
        RollingValidationSegment item = RollingValidationSegments.newRollingValidationSegment("x", "y");
        item.setOwnerId("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
