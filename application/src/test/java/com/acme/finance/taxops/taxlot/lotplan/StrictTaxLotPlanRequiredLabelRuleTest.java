package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxLotPlanRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictTaxLotPlanRequiredLabelRule rule = new StrictTaxLotPlanRequiredLabelRule("strict tax lot plan needs an entry");
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
