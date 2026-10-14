package com.acme.finance.closeops.elimination.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class EliminationScoreTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        EliminationScoreTaxRateRangeRule rule = new EliminationScoreTaxRateRangeRule(5.2, 3391.5);
        EliminationScore item = EliminationScores.newEliminationScore("x", "y");
        item.setTaxRate(3393.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
