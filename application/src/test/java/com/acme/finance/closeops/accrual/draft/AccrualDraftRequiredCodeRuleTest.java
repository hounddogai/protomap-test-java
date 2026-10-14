package com.acme.finance.closeops.accrual.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AccrualDraftRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        AccrualDraftRequiredCodeRule rule = new AccrualDraftRequiredCodeRule("accrual draft needs a value");
        AccrualDraft item = AccrualDrafts.newAccrualDraft("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
