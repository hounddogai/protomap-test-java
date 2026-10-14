package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxLotPlanCostRangeRuleTest {
    @Test
    void flagsValuesAboveCost() {
        StrictTaxLotPlanCostRangeRule rule = new StrictTaxLotPlanCostRangeRule(6.0, 4468.6);
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("x", "y");
        item.setCost(4470.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
