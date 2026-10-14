package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotExceptionRequiredFiscalPeriodRuleTest {
    @Test
    void flagsABlankFiscalPeriod() {
        TaxLotExceptionRequiredFiscalPeriodRule rule = new TaxLotExceptionRequiredFiscalPeriodRule("tax lot exception needs this field");
        TaxLotException item = TaxLotExceptions.newTaxLotException("", "");
        item.setFiscalPeriod("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
