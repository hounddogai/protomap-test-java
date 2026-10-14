package com.acme.finance.regreport.submission.submissionadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionQuotaLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        SubmissionQuotaLimitRangeRule rule = new SubmissionQuotaLimitRangeRule(120, 86400);
        SubmissionQuota item = SubmissionQuotas.newSubmissionQuota("x", "y");
        item.setLimit(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
