package com.acme.finance.leasing.lease.leasethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseRequestRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        LeaseRequestRequiredUnitRule rule = new LeaseRequestRequiredUnitRule("lease request needs an entry");
        LeaseRequest item = LeaseRequests.newLeaseRequest("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
