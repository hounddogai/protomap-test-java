package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCollateralLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalCollateralLedgerRequiredCodeRule rule = new GlobalCollateralLedgerRequiredCodeRule("global collateral ledger needs this field");
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
