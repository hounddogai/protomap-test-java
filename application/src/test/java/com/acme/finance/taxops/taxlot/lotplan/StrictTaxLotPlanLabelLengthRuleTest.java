package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxLotPlanLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        StrictTaxLotPlanLabelLengthRule rule = new StrictTaxLotPlanLabelLengthRule(16);
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("x", "y");
        item.setLabel("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
