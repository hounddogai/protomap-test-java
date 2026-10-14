package com.acme.finance.taxops.taxlot.lotplan;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictTaxLotPlanRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        StrictTaxLotPlanRequiredOwnerIdRule rule = new StrictTaxLotPlanRequiredOwnerIdRule("strict tax lot plan needs this field");
        StrictTaxLotPlan item = StrictTaxLotPlans.newStrictTaxLotPlan("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
