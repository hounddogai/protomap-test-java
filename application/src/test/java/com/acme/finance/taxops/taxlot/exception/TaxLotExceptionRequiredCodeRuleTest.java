package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotExceptionRequiredCodeRuleTest {
    @Test
    void flagsABlankCode() {
        TaxLotExceptionRequiredCodeRule rule = new TaxLotExceptionRequiredCodeRule("tax lot exception needs a value");
        TaxLotException item = TaxLotExceptions.newTaxLotException("", "");
        item.setCode("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
