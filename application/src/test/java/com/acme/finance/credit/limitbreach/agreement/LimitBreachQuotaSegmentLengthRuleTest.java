package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachQuotaSegmentLengthRuleTest {
    @Test
    void flagsALongSegment() {
        LimitBreachQuotaSegmentLengthRule rule = new LimitBreachQuotaSegmentLengthRule(80);
        LimitBreachQuota item = LimitBreachQuotas.newLimitBreachQuota("x", "y");
        item.setSegment("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setSegment("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
