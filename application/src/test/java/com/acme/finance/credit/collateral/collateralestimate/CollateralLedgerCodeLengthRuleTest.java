package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CollateralLedgerCodeLengthRule rule = new CollateralLedgerCodeLengthRule(120);
        CollateralLedger item = CollateralLedgers.newCollateralLedger("x", "y");
        item.setCode("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
