package com.acme.finance.regreport.statutoryreturn.returnestimate;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictStatutoryReturnLedgerRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        StrictStatutoryReturnLedgerRequiredCostCenterRule rule = new StrictStatutoryReturnLedgerRequiredCostCenterRule("strict statutory return ledger needs an entry");
        StrictStatutoryReturnLedger item = StrictStatutoryReturnLedgers.newStrictStatutoryReturnLedger("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
