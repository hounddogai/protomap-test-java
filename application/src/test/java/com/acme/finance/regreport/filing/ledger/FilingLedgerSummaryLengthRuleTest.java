package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingLedgerSummaryLengthRuleTest {
    @Test
    void flagsALongSummary() {
        FilingLedgerSummaryLengthRule rule = new FilingLedgerSummaryLengthRule(120);
        FilingLedger item = FilingLedgers.newFilingLedger("x", "y");
        item.setSummary("x".repeat(121));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSummary("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
