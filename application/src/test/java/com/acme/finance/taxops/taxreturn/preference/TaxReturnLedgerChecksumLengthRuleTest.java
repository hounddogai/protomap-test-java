package com.acme.finance.taxops.taxreturn.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxReturnLedgerChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        TaxReturnLedgerChecksumLengthRule rule = new TaxReturnLedgerChecksumLengthRule(64);
        TaxReturnLedger item = TaxReturnLedgers.newTaxReturnLedger("x", "y");
        item.setChecksum("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
