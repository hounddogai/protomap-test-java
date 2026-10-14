package com.acme.finance.spendctl.spendlimit.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalSpendLimitRecordBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        GlobalSpendLimitRecordBudgetRangeRule rule = new GlobalSpendLimitRecordBudgetRangeRule(4.7, 1537.8);
        GlobalSpendLimitRecord item = GlobalSpendLimitRecords.newGlobalSpendLimitRecord("x", "y");
        item.setBudget(1539.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
