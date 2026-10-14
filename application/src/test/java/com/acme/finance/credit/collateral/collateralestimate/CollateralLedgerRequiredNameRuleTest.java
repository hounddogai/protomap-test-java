package com.acme.finance.credit.collateral.collateralestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CollateralLedgerRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        CollateralLedgerRequiredNameRule rule = new CollateralLedgerRequiredNameRule("collateral ledger needs a value");
        CollateralLedger item = CollateralLedgers.newCollateralLedger("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
