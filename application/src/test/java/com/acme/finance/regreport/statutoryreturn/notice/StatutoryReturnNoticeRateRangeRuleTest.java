package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeRateRangeRuleTest {
    @Test
    void flagsValuesAboveRate() {
        StatutoryReturnNoticeRateRangeRule rule = new StatutoryReturnNoticeRateRangeRule(1.4, 474.2);
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("x", "y");
        item.setRate(475.7);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
