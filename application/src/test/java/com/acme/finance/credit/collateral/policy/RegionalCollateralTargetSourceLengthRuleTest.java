package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCollateralTargetSourceLengthRuleTest {
    @Test
    void flagsALongSource() {
        RegionalCollateralTargetSourceLengthRule rule = new RegionalCollateralTargetSourceLengthRule(80);
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("x", "y");
        item.setSource("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSource("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
