package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxLotPlanTenorDaysRangeRuleTest {
    @Test
    void flagsValuesAboveTenorDays() {
        StrictTaxLotPlanTenorDaysRangeRule rule = new StrictTaxLotPlanTenorDaysRangeRule(80, 255);
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("x", "y");
        item.setTenorDays(256);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
