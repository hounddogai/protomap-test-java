package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTaxReturnLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LenientTaxReturnLedgerRequiredCodeRule rule = new LenientTaxReturnLedgerRequiredCodeRule("lenient tax return ledger needs a value");
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
