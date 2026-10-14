package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CollateralLedgerRequiredCodeRule rule = new CollateralLedgerRequiredCodeRule("collateral ledger needs this field");
        CollateralLedger item = CollateralLedgers.newCollateralLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
