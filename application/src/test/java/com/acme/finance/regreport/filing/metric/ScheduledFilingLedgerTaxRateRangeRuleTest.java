package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        ScheduledFilingLedgerTaxRateRangeRule rule = new ScheduledFilingLedgerTaxRateRangeRule(7.7, 2824.0);
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("x", "y");
        item.setTaxRate(2825.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
