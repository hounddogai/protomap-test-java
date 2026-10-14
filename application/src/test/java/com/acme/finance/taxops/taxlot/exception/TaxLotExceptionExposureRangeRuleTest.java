package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotExceptionExposureRangeRuleTest {
    @Test
    void flagsValuesAboveExposure() {
        TaxLotExceptionExposureRangeRule rule = new TaxLotExceptionExposureRangeRule(9.5, 3682.9);
        TaxLotException item = TaxLotExceptions.newTaxLotException("x", "y");
        item.setExposure(3684.4);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
