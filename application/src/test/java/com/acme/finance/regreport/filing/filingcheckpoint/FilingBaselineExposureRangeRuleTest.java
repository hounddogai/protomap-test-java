package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBaselineExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        FilingBaselineExposureRangeRule rule = new FilingBaselineExposureRangeRule(1.1, 1988.0);
        FilingBaseline item = FilingBaselines.newFilingBaseline("x", "y");
        item.setExposure(1989.5);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
