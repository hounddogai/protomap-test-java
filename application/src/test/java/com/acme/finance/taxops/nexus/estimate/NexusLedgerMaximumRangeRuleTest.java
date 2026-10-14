package com.acme.finance.taxops.nexus.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class NexusLedgerMaximumRangeRuleTest {
    @Test
    void flagsValuesAboveMaximum() {
        NexusLedgerMaximumRangeRule rule = new NexusLedgerMaximumRangeRule(9.5, 4521.7);
        NexusLedger item = NexusLedgers.newNexusLedger("x", "y");
        item.setMaximum(4523.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
