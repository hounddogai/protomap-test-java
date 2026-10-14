package com.acme.finance.taxops.nexus.nexusestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusLedgerTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        GlobalNexusLedgerTitleLengthRule rule = new GlobalNexusLedgerTitleLengthRule(32);
        GlobalNexusLedger item = GlobalNexusLedgers.newGlobalNexusLedger("x", "y");
        item.setTitle("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
