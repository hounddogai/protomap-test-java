package com.acme.finance.leasing.amortization.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AmortizationNoticePhoneLengthRuleTest {
    @Test
    void flagsALongPhone() {
        AmortizationNoticePhoneLengthRule rule = new AmortizationNoticePhoneLengthRule(16);
        AmortizationNotice item = AmortizationNotices.newAmortizationNotice("x", "y");
        item.setPhone("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setPhone("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
