package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRecordDiscountRangeRuleTest {
    @Test
    void flagsValuesAboveDiscount() {
        CreditLineRecordDiscountRangeRule rule = new CreditLineRecordDiscountRangeRule(7.3, 2304.7);
        CreditLineRecord item = CreditLineRecords.newCreditLineRecord("x", "y");
        item.setDiscount(2306.2);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
