package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureNoticeRequiredTitleRuleTest {
    @Test
    void flagsABlankTitle() {
        ExposureNoticeRequiredTitleRule rule = new ExposureNoticeRequiredTitleRule("exposure notice needs this field");
        ExposureNotice item = ExposureNotices.newExposureNotice("", "");
        item.setTitle("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
