package com.acme.finance.regreport.submission.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalSubmissionBatchRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        SeasonalSubmissionBatchRequiredTitleRule rule = new SeasonalSubmissionBatchRequiredTitleRule("seasonal submission batch needs an entry");
        SeasonalSubmissionBatch item = SeasonalSubmissionBatches.newSeasonalSubmissionBatch("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
