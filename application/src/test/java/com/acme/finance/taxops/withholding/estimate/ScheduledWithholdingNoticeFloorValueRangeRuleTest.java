package com.acme.finance.taxops.withholding.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScheduledWithholdingNoticeFloorValueRangeRuleTest {
    @Test
    void flagsValuesAboveFloorValue() {
        ScheduledWithholdingNoticeFloorValueRangeRule rule = new ScheduledWithholdingNoticeFloorValueRangeRule(7.8, 539.6);
        ScheduledWithholdingNotice item = ScheduledWithholdingNotices.newScheduledWithholdingNotice("x", "y");
        item.setFloorValue(541.1);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
