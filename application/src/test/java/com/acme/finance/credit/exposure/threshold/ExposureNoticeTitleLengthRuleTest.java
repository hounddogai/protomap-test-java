package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ExposureNoticeTitleLengthRuleTest {
    @Test
    void flagsALongTitle() {
        ExposureNoticeTitleLengthRule rule = new ExposureNoticeTitleLengthRule(3600);
        ExposureNotice item = ExposureNotices.newExposureNotice("x", "y");
        item.setTitle("x".repeat(3601));
        assertEquals(1, rule.check(item).size(), "problems");
        item.setTitle("ok");
        assertEquals(0, rule.check(item).size(), "problems after fixing");
    }
}
