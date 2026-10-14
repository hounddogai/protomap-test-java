package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        GlobalTaxReturnLedgerFiscalPeriodLengthRule rule = new GlobalTaxReturnLedgerFiscalPeriodLengthRule(80);
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("x", "y");
        item.setFiscalPeriod("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
