package com.acme.finance.spendctl.purchasecard.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class CappedPurchaseCardMetricRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        CappedPurchaseCardMetricRequiredTitleRule rule = new CappedPurchaseCardMetricRequiredTitleRule("capped purchase card metric needs this field");
        CappedPurchaseCardMetric item = CappedPurchaseCardMetrics.newCappedPurchaseCardMetric("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
