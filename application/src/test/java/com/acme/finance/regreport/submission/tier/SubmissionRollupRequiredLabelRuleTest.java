package com.acme.finance.regreport.submission.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SubmissionRollupRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        SubmissionRollupRequiredLabelRule rule = new SubmissionRollupRequiredLabelRule("submission rollup needs an entry");
        SubmissionRollup item = SubmissionRollups.newSubmissionRollup("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
