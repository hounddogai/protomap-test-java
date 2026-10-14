package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        LimitBreachNoticeRequiredCodeRule rule = new LimitBreachNoticeRequiredCodeRule("limit breach notice needs a value");
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
