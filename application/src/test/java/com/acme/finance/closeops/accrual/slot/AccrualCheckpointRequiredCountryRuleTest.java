package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualCheckpointRequiredCountryRuleTest {
    @Test
    void flagsABlankCountry() {
        AccrualCheckpointRequiredCountryRule rule = new AccrualCheckpointRequiredCountryRule("accrual checkpoint needs this field");
        AccrualCheckpoint item = AccrualCheckpoints.newAccrualCheckpoint("", "");
        item.setCountry("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
