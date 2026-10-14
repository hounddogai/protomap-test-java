package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCollateralTargetRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TieredCollateralTargetRequiredCodeRule rule = new TieredCollateralTargetRequiredCodeRule("tiered collateral target needs an entry");
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
