package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ExposureNoticeMarginRangeRuleTest {
    @Test
    void flagsValuesAboveMargin() {
        ExposureNoticeMarginRangeRule rule = new ExposureNoticeMarginRangeRule(3.2, 3056.8);
        ExposureNotice item = ExposureNotices.newExposureNotice("x", "y");
        item.setMargin(3058.3);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
