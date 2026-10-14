package com.acme.finance.credit.collateral.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralVarianceRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CollateralVarianceRequiredLabelRule rule = new CollateralVarianceRequiredLabelRule("collateral variance needs this field");
        CollateralVariance item = CollateralVariances.newCollateralVariance("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
