package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotExceptionBookingDateRangeRuleTest {
    @Test
    void flagsValuesAboveBookingDate() {
        TaxLotExceptionBookingDateRangeRule rule = new TaxLotExceptionBookingDateRangeRule(80, 86400);
        TaxLotException item = TaxLotExceptions.newTaxLotException("x", "y");
        item.setBookingDate(86401);
        assertTrue(!rule.check(item).isEmpty(), "no problem above the range");
    }
}
