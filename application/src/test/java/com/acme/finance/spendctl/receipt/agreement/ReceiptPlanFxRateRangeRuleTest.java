package com.acme.finance.spendctl.receipt.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptPlanFxRateRangeRuleTest {
    @Test
    void flagsValuesAboveFxRate() {
        ReceiptPlanFxRateRangeRule rule = new ReceiptPlanFxRateRangeRule(6.4, 1466.3);
        ReceiptPlan item = ReceiptPlans.newReceiptPlan("x", "y");
        item.setFxRate(1467.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
