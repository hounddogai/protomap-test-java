package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalTaxReturnLedgerRequiredCodeRule rule = new GlobalTaxReturnLedgerRequiredCodeRule("global tax return ledger needs an entry");
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
