package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictReconciliationWindowRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        StrictReconciliationWindowRequiredLedgerCodeRule rule = new StrictReconciliationWindowRequiredLedgerCodeRule("strict reconciliation window needs a value");
        StrictReconciliationWindow item = StrictReconciliationWindows.newStrictReconciliationWindow("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
