package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledNexusLedgerGraceDaysRangeRuleTest {
    @Test
    void flagsValuesAboveGraceDays() {
        ScheduledNexusLedgerGraceDaysRangeRule rule = new ScheduledNexusLedgerGraceDaysRangeRule(80, 80);
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("x", "y");
        item.setGraceDays(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
