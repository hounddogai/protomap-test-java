package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationRuleDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        ReconciliationRuleDurationMinutesRangeRule rule = new ReconciliationRuleDurationMinutesRangeRule(32, 3600);
        ReconciliationRule item = ReconciliationRules.newReconciliationRule("x", "y");
        item.setDurationMinutes(3601);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
