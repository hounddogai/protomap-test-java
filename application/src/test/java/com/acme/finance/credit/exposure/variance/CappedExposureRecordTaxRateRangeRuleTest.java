package com.acme.finance.credit.exposure.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedExposureRecordTaxRateRangeRuleTest {
    @Test
    void flagsValuesAboveTaxRate() {
        CappedExposureRecordTaxRateRangeRule rule = new CappedExposureRecordTaxRateRangeRule(5.8, 918.9);
        CappedExposureRecord item = CappedExposureRecords.newCappedExposureRecord("x", "y");
        item.setTaxRate(920.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
