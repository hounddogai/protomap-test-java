package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NexusLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        NexusLedgerRequiredCodeRule rule = new NexusLedgerRequiredCodeRule("nexus ledger needs an entry");
        NexusLedger item = NexusLedgers.newNexusLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
