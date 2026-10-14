package com.acme.finance.taxops.taxlot.exception;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class TaxLotExceptionRequiredChannelRuleTest {
    @Test
    void flagsABlankChannel() {
        TaxLotExceptionRequiredChannelRule rule = new TaxLotExceptionRequiredChannelRule("tax lot exception needs an entry");
        TaxLotException item = TaxLotExceptions.newTaxLotException("", "");
        item.setChannel("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
