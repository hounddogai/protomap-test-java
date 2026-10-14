package com.acme.finance.leasing.lease.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseSlotChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        LeaseSlotChannelLengthRule rule = new LeaseSlotChannelLengthRule(64);
        LeaseSlot item = LeaseSlots.newLeaseSlot("x", "y");
        item.setChannel("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
