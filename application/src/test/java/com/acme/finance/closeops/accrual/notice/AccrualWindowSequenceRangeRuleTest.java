package com.acme.finance.closeops.accrual.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AccrualWindowSequenceRangeRuleTest {
    @Test
    void flagsValuesAboveSequence() {
        AccrualWindowSequenceRangeRule rule = new AccrualWindowSequenceRangeRule(1000, 86400);
        AccrualWindow item = AccrualWindows.newAccrualWindow("x", "y");
        item.setSequence(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
