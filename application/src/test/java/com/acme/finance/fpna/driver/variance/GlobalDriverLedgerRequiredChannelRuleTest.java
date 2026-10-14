package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverLedgerRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        GlobalDriverLedgerRequiredChannelRule rule = new GlobalDriverLedgerRequiredChannelRule("global driver ledger needs this field");
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
