package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class SubmissionRollupApprovalLimitRangeRuleTest {
    @Test
    void flagsValuesAboveApprovalLimit() {
        SubmissionRollupApprovalLimitRangeRule rule = new SubmissionRollupApprovalLimitRangeRule(5.1, 4077.0);
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("x", "y");
        item.setApprovalLimit(4078.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
