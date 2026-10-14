package com.acme.finance.leasing.lease.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LeaseThresholdNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        LeaseThresholdNotesLengthRule rule = new LeaseThresholdNotesLengthRule(64);
        LeaseThreshold item = LeaseThresholds.newLeaseThreshold("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
