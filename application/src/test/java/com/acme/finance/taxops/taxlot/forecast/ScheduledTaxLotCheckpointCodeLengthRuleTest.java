package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotCheckpointCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        ScheduledTaxLotCheckpointCodeLengthRule rule = new ScheduledTaxLotCheckpointCodeLengthRule(3600);
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
