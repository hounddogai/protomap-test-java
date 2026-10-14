package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCollateralLedgerRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        GlobalCollateralLedgerRequiredChannelRule rule = new GlobalCollateralLedgerRequiredChannelRule("global collateral ledger needs a value");
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
