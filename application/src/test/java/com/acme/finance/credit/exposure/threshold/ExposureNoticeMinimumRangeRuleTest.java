package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureNoticeMinimumRangeRuleTest {
    @Test
    void flagsValuesAboveMinimum() {
        ExposureNoticeMinimumRangeRule rule = new ExposureNoticeMinimumRangeRule(8.1, 1231.5);
        ExposureNotice item = ExposureNotices.newExposureNotice("x", "y");
        item.setMinimum(1233.0);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
