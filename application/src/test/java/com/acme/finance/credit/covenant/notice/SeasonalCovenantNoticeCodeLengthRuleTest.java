package com.acme.finance.credit.covenant.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SeasonalCovenantNoticeCodeLengthRuleTest {
    @Test
    void flagsALongCode() {
        SeasonalCovenantNoticeCodeLengthRule rule = new SeasonalCovenantNoticeCodeLengthRule(16);
        SeasonalCovenantNotice item = SeasonalCovenantNotices.newSeasonalCovenantNotice("x", "y");
        item.setCode("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCode("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
