package com.acme.finance.leasing.lease.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseBaselineChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LeaseBaselineChecksumLengthRule rule = new LeaseBaselineChecksumLengthRule(80);
        LeaseBaseline item = LeaseBaselines.newLeaseBaseline("x", "y");
        item.setChecksum("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
