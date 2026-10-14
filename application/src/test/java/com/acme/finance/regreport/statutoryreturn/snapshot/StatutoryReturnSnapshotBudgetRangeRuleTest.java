package com.acme.finance.regreport.statutoryreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnSnapshotBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        StatutoryReturnSnapshotBudgetRangeRule rule = new StatutoryReturnSnapshotBudgetRangeRule(2.1, 3158.5);
        StatutoryReturnSnapshot item = StatutoryReturnSnapshots.newStatutoryReturnSnapshot("x", "y");
        item.setBudget(3160.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
