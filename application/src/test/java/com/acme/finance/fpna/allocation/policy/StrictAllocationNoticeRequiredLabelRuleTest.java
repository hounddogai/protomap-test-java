package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        StrictAllocationNoticeRequiredLabelRule rule = new StrictAllocationNoticeRequiredLabelRule("strict allocation notice needs this field");
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
