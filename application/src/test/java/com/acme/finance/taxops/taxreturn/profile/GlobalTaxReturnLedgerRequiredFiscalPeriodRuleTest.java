package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        GlobalTaxReturnLedgerRequiredFiscalPeriodRule rule = new GlobalTaxReturnLedgerRequiredFiscalPeriodRule("global tax return ledger needs an entry");
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
