package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictFilingNoticeScoreRangeRuleTest {
    @Test
    void flagsValuesAboveScore() {
        StrictFilingNoticeScoreRangeRule rule = new StrictFilingNoticeScoreRangeRule(1.8, 823.2);
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("x", "y");
        item.setScore(824.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
