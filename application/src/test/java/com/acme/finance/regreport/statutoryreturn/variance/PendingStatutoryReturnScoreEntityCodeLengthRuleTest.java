package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStatutoryReturnScoreEntityCodeLengthRuleTest {
    @Test
    void flagsALongEntityCode() {
        PendingStatutoryReturnScoreEntityCodeLengthRule rule = new PendingStatutoryReturnScoreEntityCodeLengthRule(16);
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("x", "y");
        item.setEntityCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setEntityCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
