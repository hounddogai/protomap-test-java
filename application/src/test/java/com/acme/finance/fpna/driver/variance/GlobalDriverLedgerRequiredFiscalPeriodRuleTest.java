package com.acme.finance.fpna.driver.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalDriverLedgerRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        GlobalDriverLedgerRequiredFiscalPeriodRule rule = new GlobalDriverLedgerRequiredFiscalPeriodRule("global driver ledger needs a value");
        GlobalDriverLedger item = GlobalDriverLedgers.newGlobalDriverLedger("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
