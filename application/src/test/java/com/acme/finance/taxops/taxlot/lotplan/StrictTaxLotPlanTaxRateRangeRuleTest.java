package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictTaxLotPlanTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        StrictTaxLotPlanTaxRateRangeRule rule = new StrictTaxLotPlanTaxRateRangeRule(8.7, 4683.3);
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("x", "y");
        item.setTaxRate(4684.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
