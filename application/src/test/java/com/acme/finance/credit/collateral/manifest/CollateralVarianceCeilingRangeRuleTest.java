package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralVarianceCeilingRangeRuleTest {
    @Test
    void flagsValuesAboveCeiling() {
        CollateralVarianceCeilingRangeRule rule = new CollateralVarianceCeilingRangeRule(6.1, 1522.0);
        CollateralVariance item = CollateralVariances.newCollateralVariance("x", "y");
        item.setCeiling(1523.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
