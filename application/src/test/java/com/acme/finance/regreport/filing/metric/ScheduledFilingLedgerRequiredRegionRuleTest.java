package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        ScheduledFilingLedgerRequiredRegionRule rule = new ScheduledFilingLedgerRequiredRegionRule("scheduled filing ledger needs this field");
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
