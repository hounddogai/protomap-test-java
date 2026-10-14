package com.acme.finance.credit.collateral.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalCollateralLedgerChannelLengthRuleTest {
    @Test
    void flagsALongChannel() {
        GlobalCollateralLedgerChannelLengthRule rule = new GlobalCollateralLedgerChannelLengthRule(255);
        GlobalCollateralLedger item = GlobalCollateralLedgers.newGlobalCollateralLedger("x", "y");
        item.setChannel("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChannel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
