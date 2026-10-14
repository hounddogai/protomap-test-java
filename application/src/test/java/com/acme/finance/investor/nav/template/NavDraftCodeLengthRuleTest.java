package com.acme.finance.investor.nav.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class NavDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        NavDraftCodeLengthRule rule = new NavDraftCodeLengthRule(16);
        NavDraft item = NavDrafts.newNavDraft("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
