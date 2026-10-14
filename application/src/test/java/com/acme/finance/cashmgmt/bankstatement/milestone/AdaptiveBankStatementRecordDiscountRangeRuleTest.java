package com.acme.finance.cashmgmt.bankstatement.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveBankStatementRecordDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        AdaptiveBankStatementRecordDiscountRangeRule rule = new AdaptiveBankStatementRecordDiscountRangeRule(4.5, 4961.9);
        AdaptiveBankStatementRecord item = AdaptiveBankStatementRecords.newAdaptiveBankStatementRecord("x", "y");
        item.setDiscount(4963.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
