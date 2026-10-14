package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationRuleThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        ReconciliationRuleThresholdRangeRule rule = new ReconciliationRuleThresholdRangeRule(7.7, 932.6);
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("x", "y");
        item.setThreshold(934.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
