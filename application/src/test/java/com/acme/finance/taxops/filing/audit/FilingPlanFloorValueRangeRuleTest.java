package com.acme.finance.taxops.filing.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingPlanFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        FilingPlanFloorValueRangeRule rule = new FilingPlanFloorValueRangeRule(4.6, 3133.2);
        FilingPlan item = FilingPlans.newFilingPlan("x", "y");
        item.setFloorValue(3134.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
