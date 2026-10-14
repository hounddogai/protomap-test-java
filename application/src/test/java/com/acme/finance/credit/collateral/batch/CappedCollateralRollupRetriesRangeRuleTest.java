package com.acme.finance.credit.collateral.batch;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedCollateralRollupRetriesRangeRuleTest {
    @Test
    void flagsValuesAboveRetries() {
        CappedCollateralRollupRetriesRangeRule rule = new CappedCollateralRollupRetriesRangeRule(32, 64);
        CappedCollateralRollup item = CappedCollateralRollups.newCappedCollateralRollup("x", "y");
        item.setRetries(65);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
