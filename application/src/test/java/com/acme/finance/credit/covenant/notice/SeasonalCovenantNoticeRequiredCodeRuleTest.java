package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCovenantNoticeRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        SeasonalCovenantNoticeRequiredCodeRule rule = new SeasonalCovenantNoticeRequiredCodeRule("seasonal covenant notice needs this field");
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
