package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingNoticeRequiredRegionRuleTest {
    @Test
    void flagsABlankRegion() {
        FilingNoticeRequiredRegionRule rule = new FilingNoticeRequiredRegionRule("filing notice needs this field");
        FilingNotice item = FilingNotices.newFilingNotice("", "");
        item.setRegion("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
