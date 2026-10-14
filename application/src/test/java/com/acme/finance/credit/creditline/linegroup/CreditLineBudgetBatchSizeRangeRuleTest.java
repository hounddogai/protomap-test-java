package com.acme.finance.credit.creditline.linegroup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineBudgetBatchSizeRangeRuleTest {
    @Test
    void flagsValuesAboveBatchSize() {
        CreditLineBudgetBatchSizeRangeRule rule = new CreditLineBudgetBatchSizeRangeRule(32, 1000);
        CreditLineBudget item = CreditLineBudgets.newCreditLineBudget("x", "y");
        item.setBatchSize(1001);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
