package com.acme.finance.credit.limitbreach.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachCheckpointGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        PrimaryLimitBreachCheckpointGraceDaysRangeRule rule = new PrimaryLimitBreachCheckpointGraceDaysRangeRule(64, 255);
        PrimaryLimitBreachCheckpoint item = PrimaryLimitBreachCheckpoints.newPrimaryLimitBreachCheckpoint("x", "y");
        item.setGraceDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
