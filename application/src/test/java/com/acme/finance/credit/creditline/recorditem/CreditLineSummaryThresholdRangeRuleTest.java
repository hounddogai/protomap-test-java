package com.acme.finance.credit.creditline.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineSummaryThresholdRangeRuleTest {
    @Test
    void flagsValuesAboveThreshold() {
        CreditLineSummaryThresholdRangeRule rule = new CreditLineSummaryThresholdRangeRule(9.1, 4182.3);
        CreditLineSummary item = CreditLineSummaries.newCreditLineSummary("x", "y");
        item.setThreshold(4183.8);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
