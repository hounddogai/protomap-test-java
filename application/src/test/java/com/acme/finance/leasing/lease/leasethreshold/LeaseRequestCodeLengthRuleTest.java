package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseRequestCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LeaseRequestCodeLengthRule rule = new LeaseRequestCodeLengthRule(3600);
        LeaseRequest item = LeaseRequests.newLeaseRequest("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
