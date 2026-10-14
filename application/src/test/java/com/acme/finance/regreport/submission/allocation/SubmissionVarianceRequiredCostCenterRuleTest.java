package com.acme.finance.regreport.submission.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionVarianceRequiredCostCenterRuleTest {
    @Test
    void flagsABlankCostCenter() {
        SubmissionVarianceRequiredCostCenterRule rule = new SubmissionVarianceRequiredCostCenterRule("submission variance needs a value");
        SubmissionVariance item = SubmissionVariances.newSubmissionVariance("", "");
        item.setCostCenter("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
