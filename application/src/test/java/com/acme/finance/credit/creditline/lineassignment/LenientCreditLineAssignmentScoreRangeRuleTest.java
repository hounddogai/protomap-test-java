package com.acme.finance.credit.creditline.lineassignment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LenientCreditLineAssignmentScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        LenientCreditLineAssignmentScoreRangeRule rule = new LenientCreditLineAssignmentScoreRangeRule(6.8, 3597.5);
        LenientCreditLineAssignment item = LenientCreditLineAssignments.newLenientCreditLineAssignment("x", "y");
        item.setScore(3599.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
