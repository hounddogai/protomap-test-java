package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingNoticeCategoryLengthRuleTest {
    @Test
    void flagsALongCategory() {
        FilingNoticeCategoryLengthRule rule = new FilingNoticeCategoryLengthRule(255);
        FilingNotice item = FilingNotices.newFilingNotice("x", "y");
        item.setCategory("x".repeat(256));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setCategory("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
