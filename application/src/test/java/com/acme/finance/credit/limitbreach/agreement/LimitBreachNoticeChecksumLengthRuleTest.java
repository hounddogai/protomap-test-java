package com.acme.finance.credit.limitbreach.agreement;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class LimitBreachNoticeChecksumLengthRuleTest {
    @Test
    void flagsALongChecksum() {
        LimitBreachNoticeChecksumLengthRule rule = new LimitBreachNoticeChecksumLengthRule(1000);
        LimitBreachNotice item = LimitBreachNotices.newLimitBreachNotice("x", "y");
        item.setChecksum("x".repeat(1001));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setChecksum("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
