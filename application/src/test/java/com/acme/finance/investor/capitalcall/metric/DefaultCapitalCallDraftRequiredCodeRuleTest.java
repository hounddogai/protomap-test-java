package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCapitalCallDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        DefaultCapitalCallDraftRequiredCodeRule rule = new DefaultCapitalCallDraftRequiredCodeRule("default capital call draft needs this field");
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
