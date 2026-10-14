package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationScoreEndsAtRangeRuleTest {
    @Test
    void flagsValuesAboveEndsAt() {
        ConsolidationScoreEndsAtRangeRule rule = new ConsolidationScoreEndsAtRangeRule(16, 80);
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("x", "y");
        item.setEndsAt(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
