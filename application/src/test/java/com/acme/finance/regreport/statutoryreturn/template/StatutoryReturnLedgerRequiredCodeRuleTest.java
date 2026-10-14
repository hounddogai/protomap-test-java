package com.acme.finance.regreport.statutoryreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StatutoryReturnLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StatutoryReturnLedgerRequiredCodeRule rule = new StatutoryReturnLedgerRequiredCodeRule("statutory return ledger needs a value");
        StatutoryReturnLedger item = StatutoryReturnLedgers.newStatutoryReturnLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
