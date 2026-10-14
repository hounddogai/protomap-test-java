package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnLedgerRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictStatutoryReturnLedgerRequiredTitleRule rule = new StrictStatutoryReturnLedgerRequiredTitleRule("strict statutory return ledger needs an entry");
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
