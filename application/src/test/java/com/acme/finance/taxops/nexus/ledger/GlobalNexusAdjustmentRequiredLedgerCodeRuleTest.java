package com.acme.finance.taxops.nexus.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalNexusAdjustmentRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        GlobalNexusAdjustmentRequiredLedgerCodeRule rule = new GlobalNexusAdjustmentRequiredLedgerCodeRule("global nexus adjustment needs this field");
        GlobalNexusAdjustment item = GlobalNexusAdjustments.newGlobalNexusAdjustment("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
