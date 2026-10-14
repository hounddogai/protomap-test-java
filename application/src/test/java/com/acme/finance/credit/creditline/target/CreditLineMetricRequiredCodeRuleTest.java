package com.acme.finance.credit.creditline.target;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CreditLineMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        CreditLineMetricRequiredCodeRule rule = new CreditLineMetricRequiredCodeRule("credit line metric needs an entry");
        CreditLineMetric item = CreditLineMetrics.newCreditLineMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
