package com.acme.finance.credit.collateral.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralPlanRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CollateralPlanRequiredTitleRule rule = new CollateralPlanRequiredTitleRule("collateral plan needs a value");
        CollateralPlan item = CollateralPlans.newCollateralPlan("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
