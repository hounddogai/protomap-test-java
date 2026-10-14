package com.acme.finance.fpna.planversion.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedPlanVersionItemPrincipalRangeRuleTest {
    @Test
    void flagsValuesAbovePrincipal() {
        CappedPlanVersionItemPrincipalRangeRule rule = new CappedPlanVersionItemPrincipalRangeRule(9.0, 2020.1);
        CappedPlanVersionItem item = CappedPlanVersionItems.newCappedPlanVersionItem("x", "y");
        item.setPrincipal(2021.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
