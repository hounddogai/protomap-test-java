package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCollateralTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        RegionalCollateralTargetRequiredCodeRule rule = new RegionalCollateralTargetRequiredCodeRule("regional collateral target needs this field");
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
