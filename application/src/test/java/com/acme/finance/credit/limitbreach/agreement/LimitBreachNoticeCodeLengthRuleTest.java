package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        LimitBreachNoticeCodeLengthRule rule = new LimitBreachNoticeCodeLengthRule(3600);
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("x", "y");
        item.setCode("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
