package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictReconciliationWindowTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        StrictReconciliationWindowTitleLengthRule rule = new StrictReconciliationWindowTitleLengthRule(1000);
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("x", "y");
        item.setTitle("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
