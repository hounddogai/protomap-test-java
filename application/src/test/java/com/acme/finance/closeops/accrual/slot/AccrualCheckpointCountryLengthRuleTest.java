package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualCheckpointCountryLengthRuleTest {
    @Test
    void flagsALongCountry() {
        AccrualCheckpointCountryLengthRule rule = new AccrualCheckpointCountryLengthRule(64);
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("x", "y");
        item.setCountry("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCountry("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
