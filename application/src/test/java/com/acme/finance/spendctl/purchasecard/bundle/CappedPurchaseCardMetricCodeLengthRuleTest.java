package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPurchaseCardMetricCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        CappedPurchaseCardMetricCodeLengthRule rule = new CappedPurchaseCardMetricCodeLengthRule(255);
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("x", "y");
        item.setCode("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
