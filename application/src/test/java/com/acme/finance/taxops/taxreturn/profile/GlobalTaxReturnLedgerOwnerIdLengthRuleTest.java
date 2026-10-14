package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerOwnerIdLengthRuleTest {
    @Test
    void flagsALongOwnerId() {
        GlobalTaxReturnLedgerOwnerIdLengthRule rule = new GlobalTaxReturnLedgerOwnerIdLengthRule(64);
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("x", "y");
        item.setOwnerId("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setOwnerId("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
