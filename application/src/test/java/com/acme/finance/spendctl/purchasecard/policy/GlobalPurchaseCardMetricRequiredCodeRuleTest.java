package com.acme.finance.spendctl.purchasecard.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalPurchaseCardMetricRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        GlobalPurchaseCardMetricRequiredCodeRule rule = new GlobalPurchaseCardMetricRequiredCodeRule("global purchase card metric needs a value");
        GlobalPurchaseCardMetric item = GlobalPurchaseCardMetrics.newGlobalPurchaseCardMetric("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
