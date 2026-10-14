package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleReviewerLengthRuleTest {
    @Test
    void flagsALongReviewer() {
        LegacyPolicyBreachCycleReviewerLengthRule rule = new LegacyPolicyBreachCycleReviewerLengthRule(3600);
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("x", "y");
        item.setReviewer("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setReviewer("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
