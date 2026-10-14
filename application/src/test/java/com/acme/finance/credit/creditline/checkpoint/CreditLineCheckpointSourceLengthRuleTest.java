package com.acme.finance.credit.creditline.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineCheckpointSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        CreditLineCheckpointSourceLengthRule rule = new CreditLineCheckpointSourceLengthRule(1000);
        CreditLineCheckpoint item = CreditLineCheckpoints.newCreditLineCheckpoint("x", "y");
        item.setSource("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
