package com.acme.finance.regreport.statutoryreturn.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PendingStatutoryReturnScoreRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        PendingStatutoryReturnScoreRequiredNameRule rule = new PendingStatutoryReturnScoreRequiredNameRule("pending statutory return score needs an entry");
        PendingStatutoryReturnScore item = PendingStatutoryReturnScores.newPendingStatutoryReturnScore("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
