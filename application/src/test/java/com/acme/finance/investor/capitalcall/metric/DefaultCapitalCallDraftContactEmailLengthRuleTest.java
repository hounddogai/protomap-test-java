package com.acme.finance.investor.capitalcall.metric;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultCapitalCallDraftContactEmailLengthRuleTest {
    @Test
    void flagsALongContactEmail() {
        DefaultCapitalCallDraftContactEmailLengthRule rule = new DefaultCapitalCallDraftContactEmailLengthRule(3600);
        DefaultCapitalCallDraft item = DefaultCapitalCallDrafts.newDefaultCapitalCallDraft("x", "y");
        item.setContactEmail("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setContactEmail("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
