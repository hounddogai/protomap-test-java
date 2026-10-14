package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCollateralTargetRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        TieredCollateralTargetRequiredLabelRule rule = new TieredCollateralTargetRequiredLabelRule("tiered collateral target needs a value");
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
