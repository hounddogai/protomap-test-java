package com.acme.finance.taxops.taxreturn.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalTaxReturnLedgerTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        GlobalTaxReturnLedgerTaxRateRangeRule rule = new GlobalTaxReturnLedgerTaxRateRangeRule(4.9, 1697.6);
        GlobalTaxReturnLedger item = GlobalTaxReturnLedgers.newGlobalTaxReturnLedger("x", "y");
        item.setTaxRate(1699.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
