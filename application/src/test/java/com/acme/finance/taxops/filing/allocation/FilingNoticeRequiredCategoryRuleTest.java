package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingNoticeRequiredCategoryRuleTest {
    @Test
    void flagsABlankCategory() {
        FilingNoticeRequiredCategoryRule rule = new FilingNoticeRequiredCategoryRule("filing notice needs a value");
        FilingNotice item = FilingNotices.newFilingNotice("", "");
        item.setCategory("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
