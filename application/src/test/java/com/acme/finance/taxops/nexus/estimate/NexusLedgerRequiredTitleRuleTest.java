package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        NexusLedgerRequiredTitleRule rule = new NexusLedgerRequiredTitleRule("nexus ledger needs this field");
        NexusLedger item = NexusLedgers.newNexusLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
