package com.acme.finance.credit.limitbreach.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PrimaryLimitBreachSegmentFiscalPeriodLengthRuleTest {
    @Test
    void flagsALongFiscalPeriod() {
        PrimaryLimitBreachSegmentFiscalPeriodLengthRule rule = new PrimaryLimitBreachSegmentFiscalPeriodLengthRule(64);
        PrimaryLimitBreachSegment item = PrimaryLimitBreachSegments.newPrimaryLimitBreachSegment("x", "y");
        item.setFiscalPeriod("x".repeat(65));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setFiscalPeriod("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
