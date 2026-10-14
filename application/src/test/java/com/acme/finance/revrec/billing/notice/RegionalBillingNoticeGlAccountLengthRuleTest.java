package com.acme.finance.revrec.billing.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class RegionalBillingNoticeGlAccountLengthRuleTest {
    @Test
    void flagsALongGlAccount() {
        RegionalBillingNoticeGlAccountLengthRule rule = new RegionalBillingNoticeGlAccountLengthRule(80);
        RegionalBillingNotice item = RegionalBillingNotices.newRegionalBillingNotice("x", "y");
        item.setGlAccount("x".repeat(81));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setGlAccount("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
