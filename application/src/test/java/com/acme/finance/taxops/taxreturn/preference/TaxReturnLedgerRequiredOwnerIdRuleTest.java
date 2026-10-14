package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnLedgerRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        TaxReturnLedgerRequiredOwnerIdRule rule = new TaxReturnLedgerRequiredOwnerIdRule("tax return ledger needs a value");
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
