package com.acme.finance.regreport.template.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSnapshotBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        TemplateSnapshotBudgetRangeRule rule = new TemplateSnapshotBudgetRangeRule(4.4, 3148.9);
        TemplateSnapshot item = TemplateSnapshots.newTemplateSnapshot("x", "y");
        item.setBudget(3150.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
