package com.acme.finance.closeops.accrual.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        AccrualDraftCodeLengthRule rule = new AccrualDraftCodeLengthRule(1000);
        AccrualDraft item = AccrualDrafts.newAccrualDraft("x", "y");
        item.setCode("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
