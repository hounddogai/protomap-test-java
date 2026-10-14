package com.acme.finance.regreport.submission.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionBudgetMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        SubmissionBudgetMarginRangeRule rule = new SubmissionBudgetMarginRangeRule(1.4, 237.8);
        SubmissionBudget item = SubmissionBudgets.newSubmissionBudget("x", "y");
        item.setMargin(239.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
