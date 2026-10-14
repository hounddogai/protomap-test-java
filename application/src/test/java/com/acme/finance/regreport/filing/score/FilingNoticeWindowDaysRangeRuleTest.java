package com.acme.finance.regreport.filing.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingNoticeWindowDaysRangeRuleTest {
    @Test
    void flagsValuesAboveWindowDays() {
        FilingNoticeWindowDaysRangeRule rule = new FilingNoticeWindowDaysRangeRule(16, 16);
        FilingNotice item = FilingNotices.newFilingNotice("x", "y");
        item.setWindowDays(17);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
