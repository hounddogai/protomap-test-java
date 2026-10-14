package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class FilingNoticeRequiredLabelRuleTest {
    @Test
    void flagsABlankLabel() {
        FilingNoticeRequiredLabelRule rule = new FilingNoticeRequiredLabelRule("filing notice needs an entry");
        FilingNotice item = FilingNotices.newFilingNotice("", "");
        item.setLabel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
