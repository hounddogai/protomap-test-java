package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationScoreTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        EliminationScoreTenorDaysRangeRule rule = new EliminationScoreTenorDaysRangeRule(120, 3600);
        EliminationScore item = EliminationScores.newEliminationScore("x", "y");
        item.setTenorDays(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
