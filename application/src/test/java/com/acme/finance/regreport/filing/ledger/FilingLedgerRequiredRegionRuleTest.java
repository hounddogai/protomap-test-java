package com.acme.finance.regreport.filing.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingLedgerRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        FilingLedgerRequiredRegionRule rule = new FilingLedgerRequiredRegionRule("filing ledger needs a value");
        FilingLedger item = FilingLedgers.newFilingLedger("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
