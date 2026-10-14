package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CapitalCallDraftCodeLengthRule rule = new CapitalCallDraftCodeLengthRule(3600);
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
