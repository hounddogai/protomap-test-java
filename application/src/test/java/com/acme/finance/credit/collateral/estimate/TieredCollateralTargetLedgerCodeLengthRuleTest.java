package com.acme.finance.credit.collateral.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TieredCollateralTargetLedgerCodeLengthRuleTest {
    @Test
    void flagsALongLedgerCode() {
        TieredCollateralTargetLedgerCodeLengthRule rule = new TieredCollateralTargetLedgerCodeLengthRule(1000);
        TieredCollateralTarget item = TieredCollateralTargets.newTieredCollateralTarget("x", "y");
        item.setLedgerCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLedgerCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
