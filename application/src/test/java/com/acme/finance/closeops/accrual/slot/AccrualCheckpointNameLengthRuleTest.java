package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualCheckpointNameLengthRuleTest {
    @Test
    void flagsALongName() {
        AccrualCheckpointNameLengthRule rule = new AccrualCheckpointNameLengthRule(120);
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("x", "y");
        item.setName("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setName("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
