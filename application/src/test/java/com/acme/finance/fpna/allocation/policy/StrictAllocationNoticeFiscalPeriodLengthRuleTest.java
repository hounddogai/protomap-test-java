package com.acme.finance.fpna.allocation.policy;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictAllocationNoticeFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        StrictAllocationNoticeFiscalPeriodLengthRule rule = new StrictAllocationNoticeFiscalPeriodLengthRule(255);
        StrictAllocationNotice item = StrictAllocationNotices.newStrictAllocationNotice("x", "y");
        item.setFiscalPeriod("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
