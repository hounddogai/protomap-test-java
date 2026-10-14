package com.acme.finance.regreport.submission.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionScheduleBudgetRangeRuleTest {
    @Test
    void flagsValuesAboveBudget() {
        SubmissionScheduleBudgetRangeRule rule = new SubmissionScheduleBudgetRangeRule(4.1, 3009.1);
        SubmissionSchedule item = SubmissionSchedules.newSubmissionSchedule("x", "y");
        item.setBudget(3010.6);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
