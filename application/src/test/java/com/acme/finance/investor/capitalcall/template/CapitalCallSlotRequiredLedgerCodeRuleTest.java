package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallSlotRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        CapitalCallSlotRequiredLedgerCodeRule rule = new CapitalCallSlotRequiredLedgerCodeRule("capital call slot needs a value");
        CapitalCallSlot item = CapitalCallSlots.newCapitalCallSlot("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
