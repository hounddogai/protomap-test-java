package com.acme.finance.investor.capitalcall.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallQuotaNotesLengthRuleTest {
    @Test
    void flagsALongNotes() {
        CapitalCallQuotaNotesLengthRule rule = new CapitalCallQuotaNotesLengthRule(64);
        CapitalCallQuota item = CapitalCallQuotas.newCapitalCallQuota("x", "y");
        item.setNotes("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setNotes("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
