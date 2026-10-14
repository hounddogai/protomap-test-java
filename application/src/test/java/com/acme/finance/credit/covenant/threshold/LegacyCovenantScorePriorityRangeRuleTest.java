package com.acme.finance.credit.covenant.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyCovenantScorePriorityRangeRuleTest {
    @Test
    void flagsValuesAbovePriority() {
        LegacyCovenantScorePriorityRangeRule rule = new LegacyCovenantScorePriorityRangeRule(16, 1000);
        LegacyCovenantScore item = LegacyCovenantScores.newLegacyCovenantScore("x", "y");
        item.setPriority(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
