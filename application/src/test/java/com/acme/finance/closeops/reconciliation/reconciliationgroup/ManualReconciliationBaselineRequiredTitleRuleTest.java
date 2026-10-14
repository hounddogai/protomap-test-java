package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ManualReconciliationBaselineRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ManualReconciliationBaselineRequiredTitleRule rule = new ManualReconciliationBaselineRequiredTitleRule("manual reconciliation baseline needs a value");
        ManualReconciliationBaseline item = ManualReconciliationBaselines.newManualReconciliationBaseline("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
