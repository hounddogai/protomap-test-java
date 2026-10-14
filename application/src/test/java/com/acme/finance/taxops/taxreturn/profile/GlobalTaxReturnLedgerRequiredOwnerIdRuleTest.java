package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        GlobalTaxReturnLedgerRequiredOwnerIdRule rule = new GlobalTaxReturnLedgerRequiredOwnerIdRule("global tax return ledger needs an entry");
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
