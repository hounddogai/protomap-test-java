package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        TaxReturnLedgerTitleLengthRule rule = new TaxReturnLedgerTitleLengthRule(64);
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("x", "y");
        item.setTitle("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
