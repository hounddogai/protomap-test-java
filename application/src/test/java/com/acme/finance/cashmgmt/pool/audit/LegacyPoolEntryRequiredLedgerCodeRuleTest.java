package com.acme.finance.cashmgmt.pool.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LegacyPoolEntryRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        LegacyPoolEntryRequiredLedgerCodeRule rule = new LegacyPoolEntryRequiredLedgerCodeRule("legacy pool entry needs an entry");
        LegacyPoolEntry item = LegacyPoolEntries.newLegacyPoolEntry("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
