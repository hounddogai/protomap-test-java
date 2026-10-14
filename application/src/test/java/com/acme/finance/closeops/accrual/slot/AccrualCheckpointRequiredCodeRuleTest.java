package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualCheckpointRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualCheckpointRequiredCodeRule rule = new AccrualCheckpointRequiredCodeRule("accrual checkpoint needs an entry");
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
