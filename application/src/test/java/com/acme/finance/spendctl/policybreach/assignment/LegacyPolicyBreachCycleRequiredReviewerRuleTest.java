package com.acme.finance.spendctl.policybreach.assignment;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPolicyBreachCycleRequiredReviewerRuleTest {
    @Test
    void flagsABlankReviewer() {
        LegacyPolicyBreachCycleRequiredReviewerRule rule = new LegacyPolicyBreachCycleRequiredReviewerRule("legacy policy breach cycle needs a value");
        LegacyPolicyBreachCycle item = LegacyPolicyBreachCycles.newLegacyPolicyBreachCycle("", "");
        item.setReviewer("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
