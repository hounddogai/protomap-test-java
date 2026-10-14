package com.acme.finance.credit.collateral.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalCollateralTargetRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        RegionalCollateralTargetRequiredNameRule rule = new RegionalCollateralTargetRequiredNameRule("regional collateral target needs a value");
        RegionalCollateralTarget item = RegionalCollateralTargets.newRegionalCollateralTarget("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
