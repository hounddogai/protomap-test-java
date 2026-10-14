package com.acme.finance.credit.covenant.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CovenantScoreEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        CovenantScoreEndsAtRangeRule rule = new CovenantScoreEndsAtRangeRule(120, 120);
        CovenantScore item = CovenantScores.newCovenantScore("x", "y");
        item.setEndsAt(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
