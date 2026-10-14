package com.acme.finance.fpna.headcountplan.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientHeadcountPlanOverrideCostCenterLengthRuleTest {
    @Test
    void flagsALongCostCenter() {
        LenientHeadcountPlanOverrideCostCenterLengthRule rule = new LenientHeadcountPlanOverrideCostCenterLengthRule(3600);
        LenientHeadcountPlanOverride item = LenientHeadcountPlanOverrides.newLenientHeadcountPlanOverride("x", "y");
        item.setCostCenter("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCostCenter("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
