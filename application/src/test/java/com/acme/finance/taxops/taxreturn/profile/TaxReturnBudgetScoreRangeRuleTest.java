package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnBudgetScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        TaxReturnBudgetScoreRangeRule rule = new TaxReturnBudgetScoreRangeRule(0.6, 3418.9);
        TaxReturnBudget item = TaxReturnBudgets.newTaxReturnBudget("x", "y");
        item.setScore(3420.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
