package com.acme.finance.investor.capitalcall.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CapitalCallDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CapitalCallDraftRequiredCodeRule rule = new CapitalCallDraftRequiredCodeRule("capital call draft needs an entry");
        CapitalCallDraft item = CapitalCallDrafts.newCapitalCallDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
