package com.acme.finance.regreport.statutoryreturn.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnNoticeLimitRangeRuleTest {
    @Test
    void flagsValuesAboveLimit() {
        StatutoryReturnNoticeLimitRangeRule rule = new StatutoryReturnNoticeLimitRangeRule(16, 120);
        StatutoryReturnNotice item = StatutoryReturnNotices.newStatutoryReturnNotice("x", "y");
        item.setLimit(121);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
