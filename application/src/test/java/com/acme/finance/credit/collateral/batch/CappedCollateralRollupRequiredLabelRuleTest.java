package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedCollateralRollupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        CappedCollateralRollupRequiredLabelRule rule = new CappedCollateralRollupRequiredLabelRule("capped collateral rollup needs a value");
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
