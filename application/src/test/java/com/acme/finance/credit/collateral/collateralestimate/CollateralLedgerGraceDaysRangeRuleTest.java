package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CollateralLedgerGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        CollateralLedgerGraceDaysRangeRule rule = new CollateralLedgerGraceDaysRangeRule(120, 1000);
        CollateralLedger item = CollateralLedgers.newCollateralLedger("x", "y");
        item.setGraceDays(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
