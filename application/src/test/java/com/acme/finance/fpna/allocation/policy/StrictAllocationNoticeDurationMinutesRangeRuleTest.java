package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StrictAllocationNoticeDurationMinutesRangeRuleTest {
    @Test
    void flagsValuesAboveDurationMinutes() {
        StrictAllocationNoticeDurationMinutesRangeRule rule = new StrictAllocationNoticeDurationMinutesRangeRule(64, 80);
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("x", "y");
        item.setDurationMinutes(81);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
