package com.acme.finance.leasing.renewal.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RenewalSegmentCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        RenewalSegmentCodeLengthRule rule = new RenewalSegmentCodeLengthRule(1000);
        RenewalSegment item = RenewalSegments.newRenewalSegment("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
