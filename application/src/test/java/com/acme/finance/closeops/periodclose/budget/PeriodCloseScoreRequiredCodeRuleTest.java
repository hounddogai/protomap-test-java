package com.acme.finance.closeops.periodclose.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PeriodCloseScoreRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        PeriodCloseScoreRequiredCodeRule rule = new PeriodCloseScoreRequiredCodeRule("period close score needs an entry");
        PeriodCloseScore item = PeriodCloseScores.newPeriodCloseScore("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
