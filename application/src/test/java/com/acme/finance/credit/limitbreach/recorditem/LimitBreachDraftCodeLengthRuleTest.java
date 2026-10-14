package com.acme.finance.credit.limitbreach.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachDraftCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LimitBreachDraftCodeLengthRule rule = new LimitBreachDraftCodeLengthRule(86400);
        LimitBreachDraft item = LimitBreachDrafts.newLimitBreachDraft("x", "y");
        item.setCode("x".repeat(86401));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
