package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingLedgerRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        FilingLedgerRegionLengthRule rule = new FilingLedgerRegionLengthRule(32);
        FilingLedger item = FilingLedgers.newFilingLedger("x", "y");
        item.setRegion("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
