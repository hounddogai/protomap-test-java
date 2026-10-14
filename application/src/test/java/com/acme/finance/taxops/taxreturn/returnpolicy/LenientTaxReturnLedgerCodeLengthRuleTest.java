package com.acme.finance.taxops.taxreturn.returnpolicy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LenientTaxReturnLedgerCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LenientTaxReturnLedgerCodeLengthRule rule = new LenientTaxReturnLedgerCodeLengthRule(1000);
        LenientTaxReturnLedger item = LenientTaxReturnLedgers.newLenientTaxReturnLedger("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
