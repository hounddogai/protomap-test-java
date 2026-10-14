package com.acme.finance.closeops.reconciliation.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ReconciliationSummaryRequiredLedgerCodeRuleTest {
    @Test
    void flagsABlankLedgerCode() {
        ReconciliationSummaryRequiredLedgerCodeRule rule = new ReconciliationSummaryRequiredLedgerCodeRule("reconciliation summary needs an entry");
        ReconciliationSummary item = ReconciliationSummaries.newReconciliationSummary("", "");
        item.setLedgerCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
