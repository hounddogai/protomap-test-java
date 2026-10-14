package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStatutoryReturnScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PendingStatutoryReturnScoreRequiredCodeRule rule = new PendingStatutoryReturnScoreRequiredCodeRule("pending statutory return score needs a value");
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
