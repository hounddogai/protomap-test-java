package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotExceptionRequiredNameRuleTest {
    @Test
    void flagsABlankName() {
        TaxLotExceptionRequiredNameRule rule = new TaxLotExceptionRequiredNameRule("tax lot exception needs this field");
        TaxLotException item = TaxLotExceptions.newTaxLotException("", "");
        item.setName("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
