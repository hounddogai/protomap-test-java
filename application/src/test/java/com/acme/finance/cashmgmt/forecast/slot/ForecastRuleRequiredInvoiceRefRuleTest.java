package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class ForecastRuleRequiredInvoiceRefRuleTest {
    @Test
    void flagsABlankInvoiceRef() {
        ForecastRuleRequiredInvoiceRefRule rule = new ForecastRuleRequiredInvoiceRefRule("forecast rule needs this field");
        ForecastRule item = ForecastRules.newForecastRule("", "");
        item.setInvoiceRef("  ");
        assertEquals(1, rule.check(item).size(), "problems");
    }
}
