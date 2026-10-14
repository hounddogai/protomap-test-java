package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CreditLineMetricCodeLengthRule rule = new CreditLineMetricCodeLengthRule(80);
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("x", "y");
        item.setCode("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
