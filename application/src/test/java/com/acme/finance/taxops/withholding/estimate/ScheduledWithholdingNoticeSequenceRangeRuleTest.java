package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        ScheduledWithholdingNoticeSequenceRangeRule rule = new ScheduledWithholdingNoticeSequenceRangeRule(3600, 86400);
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
