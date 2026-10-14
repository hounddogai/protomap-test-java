package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnLedgerRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StatutoryReturnLedgerRequiredLabelRule rule = new StatutoryReturnLedgerRequiredLabelRule("statutory return ledger needs an entry");
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
