package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictReconciliationWindowRequiredEntityCodeRuleTest {
    @Test
    void flagsABlankEntityCode() {
        StrictReconciliationWindowRequiredEntityCodeRule rule = new StrictReconciliationWindowRequiredEntityCodeRule("strict reconciliation window needs an entry");
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("", "");
        item.setEntityCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
