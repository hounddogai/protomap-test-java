package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachNoticeLabelLengthRuleTest {
    @Test
    void flagsALongLabel() {
        LimitBreachNoticeLabelLengthRule rule = new LimitBreachNoticeLabelLengthRule(3600);
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("x", "y");
        item.setLabel("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setLabel("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
