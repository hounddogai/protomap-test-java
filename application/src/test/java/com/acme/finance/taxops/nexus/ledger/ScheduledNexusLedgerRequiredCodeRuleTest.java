package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ScheduledNexusLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        ScheduledNexusLedgerRequiredCodeRule rule = new ScheduledNexusLedgerRequiredCodeRule("scheduled nexus ledger needs an entry");
        ScheduledNexusLedger item = ScheduledNexusLedgers.newScheduledNexusLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
