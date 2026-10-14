package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTaxReturnLedgerRequiredOwnerIdRuleTest {
    @Test
    void flagsABlankOwnerId() {
        LenientTaxReturnLedgerRequiredOwnerIdRule rule = new LenientTaxReturnLedgerRequiredOwnerIdRule("lenient tax return ledger needs an entry");
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("", "");
        item.setOwnerId("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
