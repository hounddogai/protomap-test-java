package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictLeaseBaselineCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        StrictLeaseBaselineCodeLengthRule rule = new StrictLeaseBaselineCodeLengthRule(1000);
        StrictLeaseBaseline item = StrictLeaseBaselines.newStrictLeaseBaseline("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
