package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPurchaseCardMetricRequiredSourceRuleTest {
    @Test
    void flagsABlankSource() {
        CappedPurchaseCardMetricRequiredSourceRule rule = new CappedPurchaseCardMetricRequiredSourceRule("capped purchase card metric needs an entry");
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("", "");
        item.setSource("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
