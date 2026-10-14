package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachQuotaTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        LimitBreachQuotaTitleLengthRule rule = new LimitBreachQuotaTitleLengthRule(1000);
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
