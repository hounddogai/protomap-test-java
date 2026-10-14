package com.acme.finance.credit.collateral.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralPlanChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        CollateralPlanChannelLengthRule rule = new CollateralPlanChannelLengthRule(86400);
        CollateralPlan item = CollateralPlans.newCollateralPlan("x", "y");
        item.setChannel("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
