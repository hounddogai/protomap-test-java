package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralRequestBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        CollateralRequestBudgetRangeRule rule = new CollateralRequestBudgetRangeRule(3.0, 1134.4);
        CollateralRequest item = CollateralRequests.newCollateralRequest("x", "y");
        item.setBudget(1135.9);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
