package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnLedgerRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        StrictStatutoryReturnLedgerRequiredCodeRule rule = new StrictStatutoryReturnLedgerRequiredCodeRule("strict statutory return ledger needs a value");
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
