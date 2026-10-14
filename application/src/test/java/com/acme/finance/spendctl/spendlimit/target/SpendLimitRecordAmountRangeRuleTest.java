package com.acme.finance.spendctl.spendlimit.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SpendLimitRecordAmountRangeRuleTest {
    @Test
    void flagsValuesAboveAmount() {
        SpendLimitRecordAmountRangeRule rule = new SpendLimitRecordAmountRangeRule(0.9, 4659.8);
        SpendLimitRecord item = SpendLimitRecords.newSpendLimitRecord("x", "y");
        item.setAmount(4661.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
