package com.acme.finance.taxops.withholding.ledger;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class WithholdingEntryCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        WithholdingEntryCodeLengthRule rule = new WithholdingEntryCodeLengthRule(255);
        WithholdingEntry item = WithholdingEntries.newWithholdingEntry("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
