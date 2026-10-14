package com.acme.finance.revrec.deferral.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class DeferralNoticeRequiredUnitRuleTest {
    @Test
    void flagsABlankUnit() {
        DeferralNoticeRequiredUnitRule rule = new DeferralNoticeRequiredUnitRule("deferral notice needs a value");
        DeferralNotice item = DeferralNotices.newDeferralNotice("", "");
        item.setUnit("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
