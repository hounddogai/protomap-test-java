package com.acme.finance.regreport.submission.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictSubmissionExceptionBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        StrictSubmissionExceptionBudgetRangeRule rule = new StrictSubmissionExceptionBudgetRangeRule(0.1, 2758.0);
        StrictSubmissionException item = StrictSubmissionExceptions.newStrictSubmissionException("x", "y");
        item.setBudget(2759.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
