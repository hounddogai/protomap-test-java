package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationNoticeRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        StrictAllocationNoticeRequiredFiscalPeriodRule rule = new StrictAllocationNoticeRequiredFiscalPeriodRule("strict allocation notice needs this field");
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
