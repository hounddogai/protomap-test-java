package com.acme.finance.closeops.consolidation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ConsolidationScoreCreatedAtRangeRuleTest {
    @Test
    void flagsValuesAboveCreatedAt() {
        ConsolidationScoreCreatedAtRangeRule rule = new ConsolidationScoreCreatedAtRangeRule(64, 3600);
        ConsolidationScore item = ConsolidationScores.newConsolidationScore("x", "y");
        item.setCreatedAt(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
