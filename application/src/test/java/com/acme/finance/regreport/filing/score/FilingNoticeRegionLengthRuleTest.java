package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingNoticeRegionLengthRuleTest {
    @Test
    void flagsALongRegion() {
        FilingNoticeRegionLengthRule rule = new FilingNoticeRegionLengthRule(16);
        FilingNotice item = FilingNotices.newFilingNotice("x", "y");
        item.setRegion("x".repeat(17));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setRegion("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
