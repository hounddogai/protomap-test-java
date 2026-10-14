package com.acme.finance.leasing.lease.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseEntryNameLengthRuleTest {
    @Test
    void flagsALongName() {
        LeaseEntryNameLengthRule rule = new LeaseEntryNameLengthRule(86400);
        LeaseEntry item = LeaseEntries.newLeaseEntry("x", "y");
        item.setName("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
