package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseRequestRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LeaseRequestRequiredCodeRule rule = new LeaseRequestRequiredCodeRule("lease request needs a value");
        LeaseRequest item = LeaseRequests.newLeaseRequest("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
