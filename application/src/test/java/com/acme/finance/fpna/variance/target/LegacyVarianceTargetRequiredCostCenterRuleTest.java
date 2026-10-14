package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyVarianceTargetRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        LegacyVarianceTargetRequiredCostCenterRule rule = new LegacyVarianceTargetRequiredCostCenterRule("legacy variance target needs a value");
        LegacyVarianceTarget item = LegacyVarianceTargets.newLegacyVarianceTarget("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
