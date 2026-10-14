package com.acme.finance.regreport.filing.filingsummary;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class StrictFilingNoticeRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        StrictFilingNoticeRequiredTitleRule rule = new StrictFilingNoticeRequiredTitleRule("strict filing notice needs an entry");
        StrictFilingNotice item = StrictFilingNotices.newStrictFilingNotice("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
