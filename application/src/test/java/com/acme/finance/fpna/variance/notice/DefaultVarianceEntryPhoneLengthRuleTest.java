package com.acme.finance.fpna.variance.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DefaultVarianceEntryPhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        DefaultVarianceEntryPhoneLengthRule rule = new DefaultVarianceEntryPhoneLengthRule(32);
        DefaultVarianceEntry item = DefaultVarianceEntries.newDefaultVarianceEntry("x", "y");
        item.setPhone("x".repeat(33));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
