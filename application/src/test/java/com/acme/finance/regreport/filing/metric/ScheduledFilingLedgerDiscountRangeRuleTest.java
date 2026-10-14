package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        ScheduledFilingLedgerDiscountRangeRule rule = new ScheduledFilingLedgerDiscountRangeRule(3.9, 1899.6);
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("x", "y");
        item.setDiscount(1901.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
