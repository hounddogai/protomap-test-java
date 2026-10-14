package com.acme.finance.taxops.taxlot.forecast;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledTaxLotCheckpointExternalRefLengthRuleTest {
    @Test
    void flagsALongExternalRef() {
        ScheduledTaxLotCheckpointExternalRefLengthRule rule = new ScheduledTaxLotCheckpointExternalRefLengthRule(32);
        ScheduledTaxLotCheckpoint item = ScheduledTaxLotCheckpoints.newScheduledTaxLotCheckpoint("x", "y");
        item.setExternalRef("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setExternalRef("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
